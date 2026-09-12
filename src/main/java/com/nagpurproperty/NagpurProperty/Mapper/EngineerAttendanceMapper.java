package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.EngineerAttendanceRequest;
import com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto.EngineerAttendanceResponse;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance;
import com.nagpurproperty.NagpurProperty.Entity.EngineerAttendance.*;
import com.nagpurproperty.NagpurProperty.Service.FirebaseStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class EngineerAttendanceMapper {

    private final FirebaseStorageService firebaseStorageService;


  public EngineerAttendance toEntityForCheckIn(EngineerAttendanceRequest request,
                                Engineer engineer, LocalDateTime attendanceDateTime,
                                EngineerAttendanceStatus status,LocationStatus locationStatus,
                                 String bikeReadingPhoto){
        EngineerAttendance engineerAttendance = new EngineerAttendance();
        engineerAttendance.setEngineer(engineer);
        engineerAttendance.setAttendanceDate(attendanceDateTime.toLocalDate());
        engineerAttendance.setCheckInTime(attendanceDateTime);
        engineerAttendance.setAttendanceStatus(status);
        engineerAttendance.setCheckInLatitude(request.getLatitude());
       engineerAttendance.setCheckInLongitude(request.getLongitude());
       engineerAttendance.setCheckInAddress(request.getAddress());
       engineerAttendance.setLocationStatus(locationStatus);
       engineerAttendance.setManualBikeReadingIn(request.getManualBikeReading());
//       engineerAttendance.setOcrBikeReadingIn(ocrBikeReading);
//       engineerAttendance.setBikeReadingMatchIn(isBikeReadingMatch);
       engineerAttendance.setBikeReadingPhotoPathIn(bikeReadingPhoto);

     return  engineerAttendance;
    }

   public EngineerAttendance toEntityForCheckOut(EngineerAttendanceRequest request,
                                          Engineer engineer, LocalDateTime attendanceDateTime,
                                          EngineerAttendanceStatus status,LocationStatus locationStatus,
                                          String bikeReadingPhoto){
        EngineerAttendance engineerAttendance = new EngineerAttendance();
        engineerAttendance.setEngineer(engineer);
        engineerAttendance.setAttendanceDate(attendanceDateTime.toLocalDate());
        engineerAttendance.setCheckOutTime(attendanceDateTime);
        engineerAttendance.setAttendanceStatus(status);
        engineerAttendance.setCheckOutLatitude(request.getLatitude());
        engineerAttendance.setCheckOutLongitude(request.getLongitude());
        engineerAttendance.setCheckOutAddress(request.getAddress());
        engineerAttendance.setLocationStatus(locationStatus);
        engineerAttendance.setManualBikeReadingOut(request.getManualBikeReading());
//        engineerAttendance.setOcrBikeReadingOut(ocrBikeReading);
//        engineerAttendance.setBikeReadingMatchOut(isBikeReadingMatch);
        engineerAttendance.setBikeReadingPhotoPathOut(bikeReadingPhoto);

        Duration durationOfWorked = Duration.between(
                engineerAttendance.getCheckInTime(),
                engineerAttendance.getCheckOutTime()
        );

        engineerAttendance.setWorkedMinutes(durationOfWorked.toMinutes());

        return  engineerAttendance;
    }


   public   EngineerAttendanceResponse toResponse(EngineerAttendance attendance){
      EngineerAttendanceResponse response = new EngineerAttendanceResponse();
      response.setAttendanceId(attendance.getEngineerAttendanceId());
      response.setEngineerId(attendance.getEngineer().getId());
      response.setEngineerName(attendance.getEngineer().getName());
      response.setEngineerPhoneNo(attendance.getEngineer().getPhoneNumber());
      response.setAttendanceDate(attendance.getAttendanceDate());
      response.setCheckInTime(attendance.getCheckInTime());
      response.setAttendanceStatus(attendance.getAttendanceStatus());

      response.setCheckInLatitude(attendance.getCheckInLatitude());
      response.setCheckInLongitude(attendance.getCheckInLongitude());
      response.setCheckInAddress(attendance.getCheckInAddress());
      response.setLocationStatus(attendance.getLocationStatus());
      response.setManualBikeReadingIn(attendance.getManualBikeReadingIn());
//      response.setOcrBikeReadingIn(attendance.getOcrBikeReadingIn());
//      response.setBikeReadingMatchIn(attendance.getBikeReadingMatchIn());

          if(attendance.getBikeReadingPhotoPathIn() !=null) {
              response.setBikeReadingPhotoPathIn(firebaseStorageService.generateSignedUrl(attendance.getBikeReadingPhotoPathIn()));
          }


      response.setCheckOutTime(attendance.getCheckOutTime());
      response.setCheckOutLatitude(attendance.getCheckOutLatitude());
      response.setCheckOutLongitude(attendance.getCheckOutLongitude());
      response.setCheckOutAddress(attendance.getCheckOutAddress());
      response.setManualBikeReadingOut(attendance.getManualBikeReadingOut());
//      response.setOcrBikeReadingOut(attendance.getOcrBikeReadingOut());
//      response.setBikeReadingMatchOut(attendance.getBikeReadingMatchOut());

       if (attendance.getBikeReadingPhotoPathOut() !=null) {
           response.setBikeReadingPhotoPathOut(firebaseStorageService.generateSignedUrl(attendance.getBikeReadingPhotoPathOut()));
       }

       response.setWorkedTime(formatWorkedTime(attendance.getWorkedMinutes()));

      return response;
    }


    public String formatWorkedTime(Long workedMinutes) {

        if (workedMinutes == null) {
            return null;
        }

        long hours = workedMinutes / 60;
        long minutes = workedMinutes % 60;

        return hours + " hr " + minutes + " min";
    }


}
