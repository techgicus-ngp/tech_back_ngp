package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.*;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Exception.BusinessException;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.EngineerAttendanceMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.helper.LocationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EngineerAttendanceService {

    private final EngineerAttendanceRepository attendanceRepository;
    private final EngineerRepository engineerRepository;
    private final HolidayRepository holidayRepository;
    private final FirebaseStorageService firebaseStorageService;
    private final LocationUtil locationUtil;
    private final EngineerAttendanceMapper engineerAttendanceMapper;

    // --- config ---
    @Value("${app.attendance.start-hour:9}")
    private int attendanceStartHour;

    @Value("${app.attendance.start-minute:0}")
    private int attendanceStartMinute;

    @Value("${app.attendance.grace-period-minutes:15}")
    private int gracePeriodMinutes;

    @Value("${app.half-day.start-hour:11}")
    private int halfDayStartHour;

    @Value("${app.half-day.start-minute:0}")
    private int halfDayStartMinute;

    @Value("${app.bike.reading-tolerance:2}")
    private double bikeReadingTolerance;

    @Value("${app.location.familiar-radius-meters:500}")
    private double familiarRadiusMeters;

    @Value("${app.location.history-days:10}")
    private int locationHistoryDays;

    @Value("${attendance.fullDayMinutes:540}")   // 9 hours = 540 minutes
    private int fullDayMinutes;

    @Value("${attendance.halfDayMinutes:270}")   // 4.5 hours = 270 minutes
    private int halfDayMinutes;




    public EngineerAttendanceResponse selfMarkedEngineerAttendanceCheckIn(EngineerAttendanceRequest request, Long engineerId, MultipartFile bikeReadingPhoto) throws IOException {
        LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
        LocalDate today   = now.toLocalDate();

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(()-> new ResourceNotFoundException("Engineer not found with id : "+engineerId));

        // 2. Prevent duplicate check-in
        boolean alreadyCheckedIn = attendanceRepository
                .existsByEngineerAndAttendanceDate(engineer, today);

        if (alreadyCheckedIn) {
            throw new DuplicateRecordException("Engineer Attendance already marked for today");
        }

        // 3. Resolve PRESENT / LATE / HALF_DAY based on check-in time
        EngineerAttendanceStatus status = resolveCheckInStatus(now);

// 4. Save photo + run OCR + validate bike reading
       // String photoPath  = fileStorageUtil.savePhoto(request.getBikeReadingPhotoIn(), engineerId, "checkin");
      //  Double ocrReading = ocrUtil.extractReadingFromPhoto(bikeReadingPhoto);
      //  boolean bikeMatch = validateBikeReading(request.getManualBikeReading(), ocrReading);

        // 5. Resolve FAMILIAR / SUSPICIOUS from 10-day location history
        LocationStatus locationStatus = resolveLocationStatus(
                engineerId,
                request.getLatitude(),
                request.getLongitude()
        );

        String bikeReadingPhotoPath = firebaseStorageService.uploadFile(bikeReadingPhoto);

        // 6. Build and save entity
        EngineerAttendance attendance = engineerAttendanceMapper.toEntityForCheckIn(request,engineer,now,status,locationStatus,bikeReadingPhotoPath);


        attendanceRepository.save(attendance);
        log.info("Check-in saved for engineer {} | status={} | location={}",
                engineerId, status, locationStatus);

        EngineerAttendanceResponse response = engineerAttendanceMapper.toResponse(attendance);
        response.setMessage("Check-in successful | Status: " + status + " | Location: " + locationStatus);

        return response;

    }

    // =========================================================
    //  1. ATTENDANCE STATUS
    //  PRESENT  → 09:00 AM to 09:15 AM
    //  LATE     → after 09:15 AM
    // =========================================================

    private EngineerAttendanceStatus resolveCheckInStatus(LocalDateTime dateTime) {
        LocalTime checkInTime    = dateTime.toLocalTime();
        LocalTime  officeStart   = LocalTime.of(attendanceStartHour, attendanceStartMinute);
        LocalTime graceEnd     = officeStart.plusMinutes(gracePeriodMinutes); // 09:15
        LocalTime halfDayCutOff = LocalTime.of(halfDayStartHour,halfDayStartMinute);// half day start from 11:00

        // 09:00 - 09:15 // 8:30-9:15
        if (!checkInTime.isAfter(graceEnd)) {
            return EngineerAttendanceStatus.PRESENT;
        }
        // After 09:15 → LATE
        else if (checkInTime.isAfter(graceEnd) && !checkInTime.isAfter(halfDayCutOff)) {
            return EngineerAttendanceStatus.LATE;
        }
        // After 11:00 → Half day
        return EngineerAttendanceStatus.HALF_DAY;
    }

//    // =========================================================
//    //  2. BIKE READING VALIDATION
//    //  OCR extracts reading from photo.
//    //  If |manual - ocr| <= tolerance → match, else mismatch.
//    // =========================================================
//
//    private boolean validateBikeReading(Double manualReading, Double ocrReading) {
//        if (ocrReading == null) {
//            log.warn("OCR could not extract a reading from photo — flagging as mismatch");
//            return false;
//        }
//        double diff = Math.abs(manualReading - ocrReading);
//        boolean match = diff <= bikeReadingTolerance;
//        log.info("Bike reading — manual: {}, OCR: {}, diff: {}, match: {}",
//                manualReading, ocrReading, diff, match);
//        return match;
//    }

    // =========================================================
    //  3. LOCATION VALIDATION
    //
    //  Rule A: Engineer NOT present today
    //          → LocationStatus = FAMILIAR  (no field engineer to verify against)
    //
    //  Rule B: Engineer IS present today
    //          → Fetch engineer's last 10-day location history
    //          → If current location is within familiarRadiusMeters of ANY
    //             historical point → FAMILIAR
    //          → Otherwise → SUSPICIOUS
    // =========================================================

    private LocationStatus resolveLocationStatus(Long engineerId,
                                                 double currentLat,
                                                 double currentLon) {


        // Fetch last N days of this engineer's check-in locations
        // In resolveLocationStatus — pass cutoff date instead of days count
        List<double[]> history = attendanceRepository
                .findLocationHistory(engineerId, LocalDate.now().minusDays(locationHistoryDays));

        // ── No history found ──────────────────────────────────
        // Two possible reasons:
        // 1. Engineer is checking in for the first time ever
        // 2. Engineer has no check-in in last 10 days
        // In both cases → mark FAMILIAR (give benefit of doubt)
        // Admin can review manually if suspicious
        if (history == null || history.isEmpty()) {
            log.info("No location history for engineer {} — first time or no recent check-ins, marking FAMILIAR", engineerId);
            return EngineerAttendance.LocationStatus.FAMILIAR;
        }

        // ── Has history → compare with current location ───────
        boolean familiar = history.stream().anyMatch(point -> {
            double histLat = point[0];
            double histLon = point[1];
            return locationUtil.isWithinRadius(
                    currentLat, currentLon,
                    histLat, histLon,
                    familiarRadiusMeters
            );
        });

        LocationStatus status = familiar ? LocationStatus.FAMILIAR : LocationStatus.SUSPICIOUS;
        log.info("Location check for engineer {} → {} (checked against {} historical points)",
                engineerId, status, history.size());
        return status;
    }



     public EngineerMonthlyAttendanceResponse getEngineerMonthlyAttendance(Long engineerId,int month,int year){

         Engineer engineer = engineerRepository.findById(engineerId)
                 .orElseThrow(() -> new ResourceNotFoundException(
                         "Engineer not found: " + engineerId));

         LocalDate requestedDate = LocalDate.of(year, month, 1);
         LocalDate currentMonth = LocalDate.now(ZoneId.of("Asia/Kolkata")).withDayOfMonth(1);

         // ── Validation 1: Future month ──
         if (requestedDate.isAfter(currentMonth)) {
             throw new IllegalArgumentException(
                     "Records are not available for future dates."
             );
         }

         // ── Validation 2: Before joining date ──
         LocalDate joiningDate = engineer.getDateOfJoining().withDayOfMonth(1);
         if (requestedDate.isBefore(joiningDate)) {
             throw new IllegalArgumentException(
                     "No records found. You joined the organization on "
                             + engineer.getDateOfJoining() + "."
             );
         }

         // ── Validation 3: Before earliest attendance record ──
         //  find minimum date from attendance table
         Optional<LocalDate> earliestDate = attendanceRepository
                 .findGlobalEarliestAttendanceDate();

         if (earliestDate.isPresent()) {
             LocalDate earliestMonth = earliestDate.get().withDayOfMonth(1);
             if (requestedDate.isBefore(earliestMonth)) {
                 throw new IllegalArgumentException(
                         "Attendance records are available from "
                                 + earliestDate.get().getMonth() + " "
                                 + earliestDate.get().getYear() + " onwards."
                 );
             }
         }

         // ── Fetch records ──
         List<EngineerAttendance> records = attendanceRepository
                 .findByEngineerIdAndMonthAndYear(engineerId, month, year);

         // ── Valid month but no data ──
         if (records.isEmpty()) {
             return EngineerMonthlyAttendanceResponse.builder()
                     .engineerId(engineer.getId())
                     .engineerName(engineer.getName())
                     .month(Month.of(month).toString())
                     .year(year)
                     .totalPresent(0)
                     .totalLate(0)
                     .totalHalfDay(0)
                     .totalAbsent(0)
                     .totalWorkedHours("0h 0m")
                     .attendanceRecords(Collections.emptyList())
                     .message("No attendance marked for "
                             + Month.of(month) + " " + year + ".")

                     .build();
         }

         return buildMonthlyResponse(engineer, records, Month.of(month).toString(), year);
     }

    private EngineerMonthlyAttendanceResponse buildMonthlyResponse(Engineer engineer,
                                                                   List<EngineerAttendance> records,
                                                                   String month,
                                                                   int year) {

        // ── Count each status ──
        long presentCount = records.stream()
                .filter(a -> a.getAttendanceStatus() ==
                        EngineerAttendance.EngineerAttendanceStatus.PRESENT)
                .count();

        long lateCount = records.stream()
                .filter(a -> a.getAttendanceStatus() ==
                        EngineerAttendance.EngineerAttendanceStatus.LATE)
                .count();

        long halfDayCount = records.stream()
                .filter(a -> a.getAttendanceStatus() ==
                        EngineerAttendance.EngineerAttendanceStatus.HALF_DAY)
                .count();

        long absentCount = records.stream()
                .filter(a -> a.getAttendanceStatus() ==
                        EngineerAttendance.EngineerAttendanceStatus.ABSENT)
                .count();

        // ── Total worked hours ──
        long totalWorkedMinutes = records.stream()
                .filter(a -> a.getWorkedMinutes() != null)
                .mapToLong(EngineerAttendance::getWorkedMinutes)
                .sum();



        long totalHours   = totalWorkedMinutes / 60;
        long totalMinutes = totalWorkedMinutes % 60;
        String totalWorkedHoursFormatted = totalHours + "h " + totalMinutes + "m"; // "196h 30m"

// ── Average worked minutes per day → convert to hours and minutes ──
        double avgMinutes = records.stream()
                .filter(a -> a.getWorkedMinutes() != null && a.getWorkedMinutes() > 0)
                .mapToLong(EngineerAttendance::getWorkedMinutes)
                .average()
                .orElse(0.0);

        long avgHours   = (long) avgMinutes / 60;
        long avgMins    = (long) avgMinutes % 60;
        String avgWorkedHoursFormatted = avgHours + "h " + avgMins + "m"; // "8h 12m"


        // ── Suspicious location count ──
        long suspiciousLocationCount = records.stream()
                .filter(a -> a.getLocationStatus() ==
                        EngineerAttendance.LocationStatus.SUSPICIOUS)
                .count();

        // ── Map each record to daily summary ──
        List<EngineerDailyAttendanceResponse> dailyRecords = records.stream()
                .map(a ->
                        {
                            String workedHour = engineerAttendanceMapper.formatWorkedTime(a.getWorkedMinutes());

                      return  EngineerDailyAttendanceResponse.builder()
                        .attendanceId(a.getEngineerAttendanceId())
                        .attendanceDate(a.getAttendanceDate())
                        .attendanceStatus(a.getAttendanceStatus())
                        .checkInTime(a.getCheckInTime())
                        .checkOutTime(a.getCheckOutTime())
                        .workedHours(workedHour)
                        .locationStatus(a.getLocationStatus())
                              .note(a.getNote())
                        .build();
                        }
                ).toList();

        // ── Build summary message ──
        String message = String.format(
                "Total working days: %d | Present: %d | Late: %d | Half Day: %d | Absent: %d",
                records.size(), presentCount, lateCount, halfDayCount, absentCount
        );

        return EngineerMonthlyAttendanceResponse.builder()
                .engineerId(engineer.getId())
                .engineerName(engineer.getName())
                .engineerPhoneNo(engineer.getPhoneNumber())
                .month(month)
                .year(year)
                .totalPresent(presentCount)
                .totalLate(lateCount)
                .totalHalfDay(halfDayCount)
                .totalAbsent(absentCount)
                .totalWorkedHours(totalWorkedHoursFormatted)
                .attendanceRecords(dailyRecords)
                .message(message)
                .build();
    }


      public DateWiseAttendanceReportResponse getAttendancesByDate(LocalDate date){
          LocalDate today = LocalDate.now(ZoneId.of("Asia/Kolkata"));

          // ── Validation: future date ──
          if (date.isAfter(today)) {
              throw new IllegalArgumentException(
                      "Attendance not available for future date: " + date
              );
          }
// ── Validation: before earliest attendance record ──
          Optional<LocalDate> earliestDate = attendanceRepository
                  .findGlobalEarliestAttendanceDate();


          if (earliestDate.isEmpty()) {
              throw new IllegalArgumentException(
                      "Attendance module has not been started yet. No attendance records available."
              );
          }

         else if (earliestDate.isPresent() && date.isBefore(earliestDate.get())) {
              throw new IllegalArgumentException(
                      "Attendance records available from "
                              + earliestDate.get() + " onwards."
              );
          }

          List<Engineer> allEngineers = engineerRepository.findAllByEngineerStatus(EmployeeStatus.WORKING);

          // ── Fetch attendance records for the date ──
          List<EngineerAttendance> attendanceRecords = attendanceRepository
                  .findAllByAttendanceDate(date);


          // ── Map attendance by engineer ID for quick lookup ──
          Map<Long, EngineerAttendance> attendanceMap = attendanceRecords.stream()
                  .collect(Collectors.toMap(
                          a -> a.getEngineer().getId(),
                          a -> a
                  ));

          // ── Build per engineer status ──
          // Engineers who checked in → use their record
          // Engineers who didn't check in → mark ABSENT
          List<EngineerDateWiseAttendanceResponse> engineerStatuses =  allEngineers.stream()
                  .map(engineer -> {
                              EngineerAttendance attendance = attendanceMap.get(engineer.getId());

                              if (attendance != null) {
                                  // Engineer checked in
                                  return EngineerDateWiseAttendanceResponse.builder()
                                          .engineerId(engineer.getId())
                                          .engineerName(engineer.getName())
                                          .engineerPhoneNo(engineer.getPhoneNumber())
                                          .attendanceStatus(attendance.getAttendanceStatus())
                                          .checkInTime(attendance.getCheckInTime())
                                          .checkOutTime(attendance.getCheckOutTime())
                                          .note(attendance.getNote())

                                          .workedHours(engineerAttendanceMapper.formatWorkedTime(attendance.getWorkedMinutes()))
                                          .locationStatus(attendance.getLocationStatus())
                                          .bikeReadingCheckInPhoto(attendance.getBikeReadingPhotoPathIn()!=null?firebaseStorageService.generateSignedUrl(attendance.getBikeReadingPhotoPathIn()):null)
                                          .bikeReadingCheckOutPhoto(attendance.getBikeReadingPhotoPathOut()!=null?firebaseStorageService.generateSignedUrl(attendance.getBikeReadingPhotoPathOut()):null)
                                          .build();
                              } else {
                                  // Engineer did not check in → ABSENT
                                  return EngineerDateWiseAttendanceResponse.builder()
                                          .engineerId(engineer.getId())
                                          .engineerName(engineer.getName())
                                          .engineerPhoneNo(engineer.getPhoneNumber())
                                          .attendanceStatus(EngineerAttendanceStatus.ABSENT)
                                          .checkInTime(null)
                                          .checkOutTime(null)
                                          .workedHours("0h 0m")
                                          .locationStatus(null)
                                          .bikeReadingCheckInPhoto(null)
                                          .bikeReadingCheckOutPhoto(null)

                                          .build();
                              }
                  }).toList();

          // ── Summary counts ──
          long totalPresent  = engineerStatuses.stream()
                  .filter(e -> e.getAttendanceStatus() == EngineerAttendanceStatus.PRESENT)
                  .count();
          long totalLate     = engineerStatuses.stream()
                  .filter(e -> e.getAttendanceStatus() == EngineerAttendanceStatus.LATE)
                  .count();
          long totalHalfDay  = engineerStatuses.stream()
                  .filter(e -> e.getAttendanceStatus() == EngineerAttendanceStatus.HALF_DAY)
                  .count();
          long totalAbsent   = engineerStatuses.stream()
                  .filter(e -> e.getAttendanceStatus() == EngineerAttendanceStatus.ABSENT)
                  .count();


          return  DateWiseAttendanceReportResponse.builder()
                  .attendanceDate(date)
                  .totalEngineers(allEngineers.size())
                  .totalPresent(totalPresent)
                  .totalLate(totalLate)
                  .totalHalfDay(totalHalfDay)
                  .totalAbsent(totalAbsent)
                  .attendanceRecords(engineerStatuses)
                  .build();

      }


      public List<MonthlyAttendanceReportDto> getAllEngineerMonthlyAttendanceReport(int month,int year){

          Optional<LocalDate> earliestDate = attendanceRepository
                  .findGlobalEarliestAttendanceDate();

          LocalDate requestMonth = LocalDate.of(year,month,1);

          if (earliestDate.isPresent()) {
              LocalDate earliestMonth = earliestDate.get().withDayOfMonth(1);
              if (requestMonth.isBefore(earliestMonth)) {
                  throw new IllegalArgumentException(
                          "Attendance records are available from "
                                  + earliestDate.get().getMonth() + " "
                                  + earliestDate.get().getYear() + " onwards."
                  );
              }
          }


        List<MonthlyAttendanceReportDto> monthlyAttendanceReport = attendanceRepository
                .getMonthAttendanceReport(month,year);

        long totalDaysInMonth = YearMonth.of(year,month).lengthOfMonth();

          monthlyAttendanceReport.forEach(dto -> {
              dto.setTotalDaysInMonth(totalDaysInMonth);

              // attendancePercentage based on present + half days (0.5 each)
              double percentage = ((dto.getPresentDays() + (dto.getHalfDays() * 0.5))
                      / totalDaysInMonth) * 100.0;
              dto.setAttendancePercentage(Math.round(percentage * 100.0) / 100.0); // 2 decimal places
          });



        return monthlyAttendanceReport;
      }


      public EngineerAttendanceResponse selfMarkedEngineerCheckOut(Long engineerId,EngineerAttendanceRequest request,
                                             MultipartFile bikeReadingPhotoOut) throws IOException {

          LocalDateTime now = LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
          LocalDate today = now.toLocalDate();

          Engineer engineer = engineerRepository.findById(engineerId)
                  .orElseThrow(() -> new ResourceNotFoundException("Engineer not found with id: " + engineerId));

          // 1. Must have checked in today
          EngineerAttendance attendance = attendanceRepository
                  .findByEngineerAndAttendanceDate(engineer, today)
                  .orElseThrow(() -> new ResourceNotFoundException(
                          "No check-in found for today. Please check in first."));

          // 2. Prevent duplicate check-out
          if (attendance.getCheckOutTime() != null) {
              throw new DuplicateRecordException("Check-out already marked for today.");
          }


          // In your selfMarkedEngineerCheckOut() method
          LocalDate checkInDate = attendance.getAttendanceDate();
          if (!today.equals(checkInDate)) {
              throw new IllegalArgumentException(
                      "Check-out must be done on the same day as check-in. " +
                              "Your attendance has been auto-closed by the system."
              );
          }

          validateCheckOutBikeReading(attendance,request.getManualBikeReading());


          // 3. Upload bike-out photo to Firebase
          String bikeReadingPhotoOutPath = firebaseStorageService.uploadFile(bikeReadingPhotoOut);

          // 4. Calculate worked minutes & resolve final status
          long workedMinutes = Duration.between(attendance.getCheckInTime(), now).toMinutes();

          EngineerAttendanceStatus finalStatus = resolveCheckOutStatus(attendance.getAttendanceStatus(), workedMinutes);

          // 5. Patch the existing attendance record
          attendance.setCheckOutTime(now);
          attendance.setWorkedMinutes(workedMinutes);
          attendance.setAttendanceStatus(finalStatus);
          attendance.setManualBikeReadingOut(request.getManualBikeReading());
          attendance.setBikeReadingPhotoPathOut(bikeReadingPhotoOutPath);
          attendance.setNote(request.getNote());

          attendanceRepository.save(attendance);

          log.info("Check-out saved for engineer {} | workedMinutes={} | finalStatus={}",
                  engineerId, workedMinutes, finalStatus);

          EngineerAttendanceResponse response = engineerAttendanceMapper.toResponse(attendance);
          response.setMessage("Check-out successful | Worked: " + workedMinutes + " mins | Status: " + finalStatus);

          return response;

      }

    // In selfMarkedEngineerCheckOut() — add this before saving

    private void validateCheckOutBikeReading(
            EngineerAttendance attendance,
            Double bikeReadingOut) {

        // If engineer didn't provide checkout reading — skip
        if (bikeReadingOut == null) return;

        // If checkin reading exists — validate against it
        if (attendance.getManualBikeReadingIn() != null) {

            if (bikeReadingOut <= attendance.getManualBikeReadingIn()) {
                throw new BusinessException(
                        "Bike reading out (" + bikeReadingOut + ") must be greater than " +
                                "reading in (" + attendance.getManualBikeReadingIn() + "). " +
                                "Please check your entry."
                );
            }
        }
    }

    // =========================================================
//  CHECK-OUT STATUS RULES
//
//  Check-out cutoff  → 18:00 (6 PM)
//  Full day          → workedMinutes >= fullDayMinutes (e.g. 540 = 9h)
//  Half day          → workedMinutes >= halfDayMinutes (e.g. 270 = 4.5h)
//  Absent            → workedMinutes < halfDayMinutes
//
//  PRESENT / LATE check-in + full worked → keep original status
//  PRESENT / LATE check-in + half worked → downgrade to HALF_DAY
//  HALF_DAY check-in  + any worked       → stays HALF_DAY
//  Anyone who never checks out by 7 PM   → handled by scheduler (see below)
// =========================================================

    private EngineerAttendanceStatus resolveCheckOutStatus(
            EngineerAttendanceStatus checkInStatus,
            long workedMinutes) {

        if (workedMinutes >= fullDayMinutes) {
            // Worked full day — honour the original check-in status
            return checkInStatus;
        } else if (workedMinutes >= halfDayMinutes) {
            return EngineerAttendanceStatus.HALF_DAY;
        } else {
            return EngineerAttendanceStatus.ABSENT;
        }
    }


//    /**
//     * Returns the attendance list for a given date.
//     * If attendance hasn't been marked yet, returns all eligible engineers with no status.
//     */
//    public List<EngineerAttendanceResponse> getEngineerAttendance(LocalDate attendanceDate) {
//
//        if (holidayRepository.existsByDate(attendanceDate)) {
//            throw new HolidayException("Attendance cannot be marked. " + attendanceDate + " is a holiday.");
//        }
//
//        Optional<EngineerAttendanceSession> session = sessionRepository.findByAttendanceDate(attendanceDate);
//
//        if (session.isEmpty()) {
//            // Return all working engineers who have joined on or before this date
//            List<Engineer> engineers = engineerRepository
//                    .findAllEligibleEngineersForAttendance(EmployeeStatus.WORKING, attendanceDate);
//
//            return engineers.stream().map(eng -> {
//                EngineerAttendanceResponse res = new EngineerAttendanceResponse();
//                res.setEngineerId(eng.getId());
//                res.setEngineerName(eng.getName());
//                res.setDesignation(eng.getDesignation());
//                res.setPhoneNumber(eng.getPhoneNumber());
//                return res;
//            }).toList();
//        }
//
//        // ── Session exists — sync any newly registered engineers ──────
//        syncNewlyRegisteredEngineersIntoSession(session.get(), attendanceDate);
//
//
//        return attendanceRepository
//                .findAllByEngineerAttendanceSession_EngineerAttendanceSessionId(
//                        session.get().getEngineerAttendanceSessionId())
//                .stream()
//                .map(ea -> {
//                    EngineerAttendanceResponse res = new EngineerAttendanceResponse();
//                    res.setEngineerId(ea.getEngineer().getId());
//                    res.setEngineerName(ea.getEngineer().getName());
//                    res.setDesignation(ea.getEngineer().getDesignation());
//                    res.setPhoneNumber(ea.getEngineer().getPhoneNumber());
//                    res.setAttendanceStatus(ea.getAttendanceStatus());
//                    return res;
//                }).toList();
//    }
//
//    /**
//     * Marks or updates attendance for all engineers on a given date.
//     * Engineers not included in the request are automatically marked ABSENT.
//     */
//    public List<EngineerAttendanceResponse> markAttendance(MarkedEngineerAttendanceRequest request) {
//
//        try {
//            Optional<EngineerAttendanceSession> existingSession =
//                    sessionRepository.findByAttendanceDate(request.getAttendanceDate());
//
//            Map<Long, AttendanceStatus> statusMap = request.getAttendanceDetails()
//                    .stream()
//                    .collect(Collectors.toMap(
//                            MarkedEngineerAttendanceDetail::getEngineerId,
//                            MarkedEngineerAttendanceDetail::getAttendanceStatus
//                    ));
//
//            if (existingSession.isEmpty()) {
//                // Create new session
//                EngineerAttendanceSession newSession = new EngineerAttendanceSession();
//                newSession.setAttendanceDate(request.getAttendanceDate());
//                newSession.setCreatedAt(LocalDateTime.now());
//                newSession.setUpdatedAt(LocalDateTime.now());
//                EngineerAttendanceSession savedSession = sessionRepository.save(newSession);
//
//                List<Engineer> eligibleEngineers = engineerRepository
//                        .findAllByEngineerStatusAndDateOfJoiningLessThanEqual(
//                                EmployeeStatus.WORKING, request.getAttendanceDate());
//
//                List<EngineerAttendance> attendances = eligibleEngineers.stream().map(eng -> {
//                    EngineerAttendance ea = new EngineerAttendance();
//                    ea.setEngineer(eng);
//                    ea.setAttendanceStatus(statusMap.getOrDefault(eng.getId(), AttendanceStatus.ABSENT));
//                    ea.setEngineerAttendanceSession(savedSession);
//                    return ea;
//                }).collect(Collectors.toList());
//
//                return attendanceRepository.saveAll(attendances)
//                        .stream()
//                        .map(this::toResponse)
//                        .toList();
//            }
//
//            // ── EXISTING SESSION ──────────────────────────────────────────
//            // Sync newly registered engineers first before applying updates
//            syncNewlyRegisteredEngineersIntoSession(
//                    existingSession.get(), request.getAttendanceDate());
//
//            // Update existing session
//            List<EngineerAttendance> existing =
//                    attendanceRepository.findAllByEngineerAttendanceSession(existingSession.get());
//
//            for (EngineerAttendance ea : existing) {
//                AttendanceStatus newStatus = statusMap.get(ea.getEngineer().getId());
//                if (newStatus != null) {
//                    ea.setAttendanceStatus(newStatus);
//                }
//            }
//
//            return attendanceRepository.saveAll(existing)
//                    .stream()
//                    .map(this::toResponse)
//                    .toList();
//        }
//        catch (DataIntegrityViolationException exception){
//            throw new AttendanceAlreadyMarkedException(
//                    "Attendance for " + request.getAttendanceDate() +
//                            " is already being marked by someone else. Please refresh and try again."
//            );
//        }
//    }
//
//    /**
//     * Generates monthly attendance report for all engineers.
//     * PRESENT = 1 day, HALF_DAY = 0.5 day, ABSENT = 0.
//     */
//    public List<EngineerMonthlyAttendanceReportResponse> getMonthlyReport(LocalDate monthStartDate) {
//        LocalDate monthEndDate = monthStartDate.plusMonths(1);
//
//        List<Engineer> engineers = engineerRepository
//                .findAllEngineersActiveInMonth(monthStartDate, monthEndDate);
//
//        // Fetch all holidays in this month once — reuse for all engineers
//        // key: date → holiday name or just mark as HOLIDAY
//        Set<LocalDate> holidayDates = holidayRepository
//                .findAllByDateBetween(monthStartDate, monthEndDate.minusDays(1))
//                .stream()
//                .map(Holiday::getDate)
//                .collect(Collectors.toSet());
//
//        // Fetch ALL attendance records for this month in one query
//        // Then group by engineerId for fast lookup
//        // Map<engineerId, Map<date, AttendanceStatus>>
//        Map<Long, Map<LocalDate, AttendanceStatus>> allAttendanceMap =
//                buildAttendanceMap(engineers, monthStartDate, monthEndDate);
//
//        // Month label e.g. "JANUARY 2026"
//        String monthLabel = monthStartDate
//                .format(DateTimeFormatter.ofPattern("MMMM yyyy"))
//                .toUpperCase();
//
//        return engineers.stream().map(eng -> {
//            Map<LocalDate, AttendanceStatus> engineerAttendance =
//                    allAttendanceMap.getOrDefault(eng.getId(), Collections.emptyMap());
//
//            // Build full calendar — every day of the month
//            List<DailyAttendanceDto> calendar = new ArrayList<>();
//
//            int presentCount = 0;
//            int halfDayCount = 0;
//            int absentCount = 0;
//            int markedDaysCount = 0;
//
//            LocalDate cursor = monthStartDate;
//            while (cursor.isBefore(monthEndDate)) {
//
//                String dayName = cursor.getDayOfWeek().name(); // MONDAY, TUESDAY...
//                boolean isSunday = cursor.getDayOfWeek() == DayOfWeek.SUNDAY;
//                boolean isHoliday = holidayDates.contains(cursor);
//
//                // Engineer not yet joined on this date
//                boolean notYetJoined = cursor.isBefore(eng.getDateOfJoining());
//
//                // Engineer already left on this date
//                boolean alreadyLeft = eng.getLastWorkingDate() != null
//                        && cursor.isAfter(eng.getLastWorkingDate());
//
//                String typeOfDay;
//                String statusLabel;
//
//                if (notYetJoined || alreadyLeft) {
//                    // Days before joining or after leaving → NOT APPLICABLE
//                    typeOfDay = "NOT_APPLICABLE";
//                    statusLabel = "NOT_APPLICABLE";
//
//                } else if (isSunday) {
//                    typeOfDay = "WEEK_OFF";
//                    statusLabel = "WEEK_OFF";
//
//                } else if (isHoliday) {
//                    typeOfDay = "HOLIDAY";
//                    statusLabel = "HOLIDAY";
//
//                } else {
//                    // Normal working day
//                    typeOfDay = "WORKING_DAY";
//                    AttendanceStatus status = engineerAttendance.get(cursor);
//
//                    if (status == null) {
//                        // Attendance session not created for this date yet
//                        // Could be a future date or attendance not marked
//                        statusLabel = cursor.isAfter(LocalDate.now())
//                                ? "UPCOMING"
//                                : "NOT_MARKED";
//                    } else {
//                        markedDaysCount++;
//                        statusLabel = status.name(); // PRESENT / ABSENT / HALF_DAY
//
//                        if (status == AttendanceStatus.PRESENT) presentCount++;
//                        else if (status == AttendanceStatus.HALF_DAY) halfDayCount++;
//                        else if (status == AttendanceStatus.ABSENT) absentCount++;
//                    }
//                }
//
//                calendar.add(new DailyAttendanceDto(cursor, dayName, statusLabel, typeOfDay));
//                cursor = cursor.plusDays(1);
//            }
//
//
//            EngineerMonthlyAttendanceReportResponse report =
//                    new EngineerMonthlyAttendanceReportResponse();
//            report.setEngineerId(eng.getId());
//            report.setEngineerName(eng.getName());
//            report.setDesignation(eng.getDesignation());
//            report.setMonth(monthLabel);
//            report.setAttendanceMarkedDays(markedDaysCount);
//            report.setPresentDay(presentCount);
//            report.setHalfDay(halfDayCount);
//            report.setLeaves(absentCount);
//            report.setAttendance(calendar);
//            return report;
//
//        }).toList();
//
//
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // KEY FIX: sync newly registered engineers into existing session
//    //
//    // Scenario: Attendance already marked for 2026-01-15 with 3 engineers.
//    // Then a new engineer is registered with joinDate 2026-01-10.
//    // Next time attendance is fetched/marked for 2026-01-15, this method
//    // detects the new engineer is missing from the session and adds them
//    // with ABSENT status (safe default — admin can update if needed).
//    // ─────────────────────────────────────────────────────────────────
//    private void syncNewlyRegisteredEngineersIntoSession(EngineerAttendanceSession session,
//                                                         LocalDate attendanceDate) {
//        // All engineers currently recorded in this session
//        List<EngineerAttendance> currentAttendances =
//                attendanceRepository.findAllByEngineerAttendanceSession(session);
//
//        // Set of engineer IDs already in this session
//        Set<Long> alreadyPresentIds = currentAttendances.stream()
//                .map(ea -> ea.getEngineer().getId())
//                .collect(Collectors.toSet());
//
//        // All eligible engineers for this date
//        List<Engineer> allEligible = engineerRepository
//                .findAllEligibleEngineersForAttendance(
//                        EmployeeStatus.WORKING, attendanceDate);
//
//        // Find engineers who are eligible but NOT yet in the session
//        List<Engineer> newEngineers = allEligible.stream()
//                .filter(eng -> !alreadyPresentIds.contains(eng.getId()))
//                .collect(Collectors.toList());
//
//        // Nothing new to sync
//        if (newEngineers.isEmpty()) {
//            return;
//        }
//
//        // Add new engineers with ABSENT as safe default
//        List<EngineerAttendance> newAttendances = newEngineers.stream()
//                .map(eng -> {
//                    EngineerAttendance ea = new EngineerAttendance();
//                    ea.setEngineer(eng);
//                    ea.setEngineerAttendanceSession(session);
//                    ea.setAttendanceStatus(AttendanceStatus.ABSENT);
//                    return ea;
//                }).collect(Collectors.toList());
//
//        attendanceRepository.saveAll(newAttendances);
//    }
//
//    // ─────────────────────────────────────────────────────────────────
//    // Build attendance map for all engineers in one shot
//    // Map<engineerId, Map<attendanceDate, AttendanceStatus>>
//    // ─────────────────────────────────────────────────────────────────
//    private Map<Long, Map<LocalDate, AttendanceStatus>> buildAttendanceMap(
//            List<Engineer> engineers, LocalDate monthStart, LocalDate monthEnd) {
//
//        Map<Long, Map<LocalDate, AttendanceStatus>> result = new HashMap<>();
//
//        for (Engineer eng : engineers) {
//            List<EngineerAttendance> records = attendanceRepository
//                    .findAllByEngineerIdAndMonth(eng.getId(), monthStart, monthEnd);
//
//            Map<LocalDate, AttendanceStatus> dateStatusMap = records.stream()
//                    .collect(Collectors.toMap(
//                            ea -> ea.getEngineerAttendanceSession().getAttendanceDate(),
//                            EngineerAttendance::getAttendanceStatus
//                    ));
//
//            result.put(eng.getId(), dateStatusMap);
//        }
//
//        return result;
//    }
//
//
//
//    private EngineerAttendanceResponse toResponse(EngineerAttendance ea) {
//        EngineerAttendanceResponse res = new EngineerAttendanceResponse();
//        res.setEngineerId(ea.getEngineer().getId());
//        res.setEngineerName(ea.getEngineer().getName());
//        res.setDesignation(ea.getEngineer().getDesignation());
//        res.setPhoneNumber(ea.getEngineer().getPhoneNumber());
//        res.setAttendanceStatus(ea.getAttendanceStatus());
//        return res;
//    }
}