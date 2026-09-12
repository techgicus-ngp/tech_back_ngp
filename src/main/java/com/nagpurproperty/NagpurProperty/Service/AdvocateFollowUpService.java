package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.*;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.response.EngineerResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import com.nagpurproperty.NagpurProperty.Exception.AssignmentAlreadyCompletedException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.AdvocateFollowUpMapper;
import com.nagpurproperty.NagpurProperty.Repository.AdvocateAssignmentRepository;
import com.nagpurproperty.NagpurProperty.Repository.AdvocateFollowUpRepository;
import com.nagpurproperty.NagpurProperty.Repository.AdvocateFollowUpTransferHistoryRepository;
import com.nagpurproperty.NagpurProperty.Repository.EmployeeRegisterRepository;
import org.apache.juli.logging.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;

@Service
public class AdvocateFollowUpService {


    private AdvocateAssignmentRepository advocateAssignmentRepository;
    private AdvocateFollowUpRepository advocateFollowUpRepository;
    private AdvocateFollowUpMapper advocateFollowUpMapper;
    private EmployeeRegisterRepository employeeRegisterRepository;
    private AdvocateFollowUpTransferHistoryRepository followUpTransferHistoryRepository;
    private FirebaseStorageService firebaseStorageService;
   // private FileService fileService;


    @Autowired
    public AdvocateFollowUpService(AdvocateAssignmentRepository advocateAssignmentRepository, AdvocateFollowUpRepository advocateFollowUpRepository, AdvocateFollowUpMapper advocateFollowUpMapper, EmployeeRegisterRepository employeeRegisterRepository, AdvocateFollowUpTransferHistoryRepository followUpTransferHistoryRepository, FirebaseStorageService firebaseStorageService) {
        this.advocateAssignmentRepository = advocateAssignmentRepository;
        this.advocateFollowUpRepository = advocateFollowUpRepository;
        this.advocateFollowUpMapper = advocateFollowUpMapper;
        this.employeeRegisterRepository = employeeRegisterRepository;
        this.followUpTransferHistoryRepository = followUpTransferHistoryRepository;
        this.firebaseStorageService = firebaseStorageService;
    }

   
   

    @Transactional
    public AdvocateFollowUpResponse addFollowUp(Long advocateAssignmentId, AdvocateFollowUpRequest advocateFollowUpRequest, Long currentUserId, MultipartFile img) throws IOException {
        AdvocateAssignment advocateAssignment = advocateAssignmentRepository.findById(advocateAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate Assignment not found with id  : "+advocateAssignmentId));

        EmployeeRegister followUpCreator = employeeRegisterRepository.findById(currentUserId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+currentUserId));

        LocalDate followUpDate = advocateFollowUpRequest.getFollowUpDate();
        LocalDate nextFollowUpDate = advocateFollowUpRequest.getNextFollowUpDate();

        // check if the nextFollowUp date is lesser than the followUp Date
        if (nextFollowUpDate !=null) {
            if (nextFollowUpDate.isBefore(followUpDate)) {
                throw new IllegalArgumentException(
                        "Next follow-up date cannot be earlier than the follow-up date. " +
                                "Follow-up date is: " + followUpDate +
                                ", but next follow-up date is: " + nextFollowUpDate + "."
                );
            }
        }

        //  assignment is already completed -> cannot add the followUp
        if(advocateAssignment.getStatus().equals(WorkStatus.COMPLETED)){
            throw new AssignmentAlreadyCompletedException("Assignment is already complete.So, you can not add the followUp.");
        }



        // RULE 1 : Follow-up date cannot be earlier than assigned date
        if (followUpDate.isBefore(advocateAssignment.getAssignedDate())){
            throw new IllegalArgumentException("Follow-up date cannot be earlier than the assigned date. Assigned date: "
                    + advocateAssignment.getAssignedDate() + ", Follow-up date: " + followUpDate);
        }

        // Check: follow-up date cannot be in the future
        if (followUpDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Follow-up date cannot be in the future.");
        }


        //  RULE 2: If marking COMPLETE → validate date logic
        //  advocateAssignment.setStatus(advocateFollowUpRequest.getStatus());
        if (advocateFollowUpRequest.getStatus().equals(WorkStatus.COMPLETED)) {

            // Check: latest follow-up logic
            LocalDate latestFollowUpDate = advocateFollowUpRepository
                    .findMaxFollowUpDateByAssignment(advocateAssignment);

            // If latest date exists and request date is before it → invalid
            if (latestFollowUpDate != null && followUpDate.isBefore(latestFollowUpDate)) {
                throw new IllegalArgumentException("The most recent follow-up happened on "+
                        latestFollowUpDate + ", but you are trying to mark the assignment as completed on " +
                        followUpDate + ", which is earlier date.");
            }

            advocateAssignment.setCompletedDate(advocateFollowUpRequest.getFollowUpDate());
        }

        advocateAssignment.setStatus(advocateFollowUpRequest.getStatus());
        advocateAssignmentRepository.save(advocateAssignment);

        AdvocateFollowUp advocateFollowUp = advocateFollowUpMapper.convertRequestIntoEntity(advocateFollowUpRequest);
        advocateFollowUp.setAssignment(advocateAssignment);
       // advocateFollowUp.setPerformedBy(followUpCreator);
        if (advocateFollowUpRequest.getStatus().equals(WorkStatus.COMPLETED)){
            advocateFollowUp.setNextFollowUpDate(null);
        }

        String uploadImg = null;

        if (img !=null && !img.isEmpty()){
           uploadImg = firebaseStorageService.uploadFile(img);
        }

        advocateFollowUp.setImg(uploadImg);

        advocateFollowUpRepository.save(advocateFollowUp);

        AdvocateFollowUpResponse advocateFollowUpResponse = advocateFollowUpMapper.convertEntityToResponse(advocateFollowUp);
        attachSignedUrls(advocateFollowUp,advocateFollowUpResponse);

        return advocateFollowUpResponse;
    }


    public Page<AdvocateFollowUpResponse> getFollowUpListByAssignment(Long advocateAssignmentId, int page, int size){
        AdvocateAssignment advocateAssignment = advocateAssignmentRepository.findById(advocateAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate Assignment not found with id  : "+advocateAssignmentId));

        Pageable pageable = PageRequest.of(page,size, Sort.by("followUpDate").descending());

        Page<AdvocateFollowUp> advocateFollowUps = advocateFollowUpRepository.findAllByAssignment(advocateAssignment,pageable);

        return advocateFollowUps.map(this::convertFollowUpIntoResponse);

    }


    public AdvocateFollowUpResponse getFollowUpById(Long followUpId){
        AdvocateFollowUp advocateFollowUp = advocateFollowUpRepository.findById(followUpId)
                .orElseThrow(()-> new ResourceNotFoundException("Follow Up not found by id : "+followUpId));

        AdvocateFollowUpResponse advocateFollowUpResponse = advocateFollowUpMapper.convertEntityToResponse(advocateFollowUp);
         attachSignedUrls(advocateFollowUp,advocateFollowUpResponse);
        return advocateFollowUpResponse;
    }

    public AdvocateFollowUpResponse updateFollowUpById(Long followUpId,AdvocateFollowUpRequest request,MultipartFile img) throws IOException {
        AdvocateFollowUp advocateFollowUp = advocateFollowUpRepository.findById(followUpId)
                .orElseThrow(()-> new ResourceNotFoundException("Follow Up not found by id : "+followUpId));

        AdvocateAssignment advocateAssignment = advocateFollowUp.getAssignment();

        // if assignment is already completed -> cannot update the followUp
        if(advocateAssignment.getStatus().equals(WorkStatus.COMPLETED)){
            throw new AssignmentAlreadyCompletedException("Assignment is already complete.So, you can not edit the followUp.");
        }

        LocalDate followUpDate = request.getFollowUpDate();
        LocalDate assignedDate = advocateAssignment.getAssignedDate();
        LocalDate nextFollowUpDate = request.getNextFollowUpDate();


        // RULE 1 : Follow-up date cannot be earlier than assigned date
        if (followUpDate.isBefore(assignedDate)){
            throw new IllegalArgumentException("Follow-up date cannot be before assignment assigned date.");
        }

        // Check: follow-up date cannot be in the future
        if (followUpDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Follow-up date cannot be in the future.");
        }


        // check if the nextFollowUp date is lesser than the followUp Date
        if (nextFollowUpDate !=null) {
            if (nextFollowUpDate.isBefore(followUpDate)) {
                throw new IllegalArgumentException(
                        "Next follow-up date cannot be earlier than the follow-up date. " +
                                "Follow-up date is: " + followUpDate +
                                ", but next follow-up date is: " + nextFollowUpDate + "."
                );
            }
        }

        // RULE 2 :  If marking COMPLETED → date must be valid
        if(request.getStatus().equals(WorkStatus.COMPLETED)){

            // Check: latest follow-up logic
            LocalDate latestFollowUpDate = advocateFollowUpRepository
                    .findMaxFollowUpDateByAssignment(advocateAssignment);

            // If latest date exists and request date is before it → invalid
            if (latestFollowUpDate != null && followUpDate.isBefore(latestFollowUpDate)) {
                throw new IllegalArgumentException("The most recent follow-up happened on " +
                        latestFollowUpDate + ", but you are trying to mark the assignment as completed on " +
                        followUpDate + ", which is earlier date.");
            }

            advocateAssignment.setStatus(request.getStatus());
            advocateAssignment.setCompletedDate(request.getFollowUpDate());
        }
        else{
            // If not completed → update assignment status to IN_PROGRESS
            advocateAssignment.setStatus(request.getStatus());
        }
        advocateAssignmentRepository.save(advocateAssignment);

        advocateFollowUpMapper.updateFollowUp(request,advocateFollowUp);


        if (request.getStatus().equals(WorkStatus.COMPLETED)){
            advocateFollowUp.setNextFollowUpDate(null);
        }

        String uploadImg = null;

        if (img !=null && !img.isEmpty()){
            uploadImg = firebaseStorageService.uploadFile(img);
        }

        advocateFollowUp.setImg(uploadImg);

        advocateFollowUpRepository.save(advocateFollowUp);

        AdvocateFollowUpResponse advocateFollowUpResponse = advocateFollowUpMapper.convertEntityToResponse(advocateFollowUp);
        attachSignedUrls(advocateFollowUp,advocateFollowUpResponse);
        return advocateFollowUpResponse;
    }

    @Transactional
    public String deleteFollowUpById(Long followUpId){
        AdvocateFollowUp advocateFollowUp = advocateFollowUpRepository.findById(followUpId)
                .orElseThrow(()-> new ResourceNotFoundException("Follow Up not found by id : "+followUpId));

        AdvocateAssignment advocateAssignment = advocateFollowUp.getAssignment();
        if (advocateAssignment.getStatus().equals(WorkStatus.COMPLETED) && advocateFollowUp.getStatus().equals(WorkStatus.COMPLETED)){
            advocateAssignment.setStatus(WorkStatus.IN_PROGRESS);
            advocateAssignment.setCompletedDate(null);

            advocateAssignmentRepository.save(advocateAssignment);
        }

        firebaseStorageService.deleteFile(advocateFollowUp.getImg());
        advocateFollowUpRepository.delete(advocateFollowUp);


        return "Advocate followUp delete successfully.";
    }


    public Page<UpcomingFollowUpResponse> getUpcomingFollowUps(String period, Long employeeId,
                                                               Long advocateId, LocalDate toDate,
                                                               int page, int size){


        LocalDate startDate;
        LocalDate endDate;
        LocalDate todayDate = LocalDate.now();

        switch (period.toUpperCase()){
            case "TODAY":
                startDate = endDate=todayDate;
                break;
            case "WEEK":
                startDate=todayDate;
                endDate = todayDate.with(DayOfWeek.SUNDAY);
                break;
            case "MONTH":
                startDate = todayDate;
                endDate = todayDate.withDayOfMonth(todayDate.lengthOfMonth());
                break;
            case "CUSTOM":
                if (toDate == null)
                    throw new IllegalArgumentException("fromDate and toDate required for CUSTOM");
                startDate = toDate;
                endDate = toDate;
                break;
            default:
                throw new IllegalArgumentException("Invalid filterType: " + period);

        }

        Pageable pageable = PageRequest.of(page,size,Sort.by("nextFollowUpDate").ascending());

        Page<AdvocateFollowUp> followUps = advocateFollowUpRepository.findUpcomingFollowUps(startDate,endDate,employeeId,advocateId,pageable);


        return followUps.map(this::convertFollowUpIntoUpcomingFollowUpResponse);

    }


    public Page<PastFollowUpResponse> getPastFollowUps(String period, Long employeeId,
                                                       Long advocateId, LocalDate fromDate, LocalDate toDate,
                                                       int page, int size,
                                                       WorkStatus status){

        LocalDate startDate;
        LocalDate endDate;
        LocalDate todayDate = LocalDate.now();

        switch (period.toUpperCase()){
            case "TODAY":
                startDate = endDate=todayDate;
                break;
            case "WEEK":
                startDate=todayDate.with(DayOfWeek.MONDAY);
                endDate = todayDate.with(DayOfWeek.SUNDAY);
                break;
            case "MONTH":
                startDate = todayDate.withDayOfMonth(1);
                endDate = todayDate.withDayOfMonth(todayDate.lengthOfMonth());
                break;
            case "CUSTOM":
                if (fromDate == null || toDate == null)
                    throw new IllegalArgumentException("fromDate and toDate required for CUSTOM");
                startDate = fromDate;
                endDate = toDate;
                break;
            default:
                throw new IllegalArgumentException("Invalid filterType: " + period);

        }

        Pageable pageable = PageRequest.of(page,size,Sort.by("followUpDate").descending());

        Page<AdvocateFollowUp> advocateFollowUps = advocateFollowUpRepository.findPastFollowUps(startDate,endDate,employeeId,advocateId,status,pageable);


        return advocateFollowUps.map(this::convertFollowUpIntoPastFollowUpResponse);

    }


//    @Transactional
//    public String transferFollowUps(FollowUpTransferRequest request){
//
//        EmployeeRegister toEmployee = employeeRegisterRepository.findByEmployeeIdAndEmployeeStatus(request.getToEmployeeId(),EmployeeStatus.WORKING)
//                .orElseThrow(()-> new ResourceNotFoundException("Employee is not working with id : "+request.getToEmployeeId()));
//
//
//        for (Long followupId : request.getFollowupIds()){
//            AdvocateFollowUp followUp = advocateFollowUpRepository.findById(followupId)
//                    .orElseThrow(()-> new ResourceNotFoundException("Follow up not found with id : "+followupId));
//
//            // Create history record
//            AdvocateFollowUpTransferHistory history = new AdvocateFollowUpTransferHistory();
//            history.setFollowUp(followUp);
//
//            if (request.getFromEmployeeId() != null) {
//                EmployeeRegister fromEmployee = employeeRegisterRepository.findById(request.getFromEmployeeId())
//                        .orElse(null);
//                history.setFromEmployee(fromEmployee);
//            }
//
//            history.setToEmployee(toEmployee);
//            history.setTransferType(request.getTransferType());
//            history.setReason(request.getReason());
//
//            followUpTransferHistoryRepository.save(history);
//
//            // Update current handler in follow-up table
//            followUp.setTransferredToEmployee(toEmployee);
//            advocateFollowUpRepository.save(followUp);
//        }
//
//        return "Follow-up transfer successfully.";
//    }


    private AdvocateFollowUpResponse convertFollowUpIntoResponse(AdvocateFollowUp advocateFollowUp){
        AdvocateFollowUpResponse response = advocateFollowUpMapper.convertEntityToResponse(advocateFollowUp);
        attachSignedUrls(advocateFollowUp,response);
        return response;
    }



    private UpcomingFollowUpResponse convertFollowUpIntoUpcomingFollowUpResponse(AdvocateFollowUp followUp){

        AdvocateAssignment assignment = followUp.getAssignment();

        UpcomingFollowUpResponse upcomingFollowUpResponse = new UpcomingFollowUpResponse();
        upcomingFollowUpResponse.setAssignmentId(assignment.getAdvocateAssignmentId());
        upcomingFollowUpResponse.setFollowUpId(followUp.getAdvocateFollowUpId());
        upcomingFollowUpResponse.setAdvocateId(assignment.getAdvocate().getAdvocateId());
        upcomingFollowUpResponse.setAdvocateName(assignment.getAdvocate().getAdvocateName());
        upcomingFollowUpResponse.setEmployeeId(assignment.getEmployeeRegister().getEmployeeId());
        upcomingFollowUpResponse.setEmployeeName(assignment.getEmployeeRegister().getEmployeeName());
        upcomingFollowUpResponse.setWorkDescription(assignment.getWorkDescription());
        upcomingFollowUpResponse.setPreviousFollowUpDate(followUp.getFollowUpDate());
        upcomingFollowUpResponse.setUpcomingFollowUpDate(followUp.getNextFollowUpDate());
        upcomingFollowUpResponse.setStatus(followUp.getStatus());
        upcomingFollowUpResponse.setPreviousFollowUpRemark(followUp.getRemark());
        upcomingFollowUpResponse.setPreviousFollowUpOutcome(followUp.getOutCome());
       // upcomingFollowUpResponse.setImg(followUp.getImg());
        String image = firebaseStorageService.generateSignedUrl(followUp.getImg());
        upcomingFollowUpResponse.setImg(image);

        return upcomingFollowUpResponse;
    }


    public PastFollowUpResponse convertFollowUpIntoPastFollowUpResponse(AdvocateFollowUp followUp){

        AdvocateAssignment assignment = followUp.getAssignment();

        PastFollowUpResponse pastFollowUpResponse = new PastFollowUpResponse();
        pastFollowUpResponse.setAssignmentId(assignment.getAdvocateAssignmentId());
        pastFollowUpResponse.setFollowUpId(followUp.getAdvocateFollowUpId());
        pastFollowUpResponse.setAdvocateId(assignment.getAdvocate().getAdvocateId());
        pastFollowUpResponse.setAdvocateName(assignment.getAdvocate().getAdvocateName());
        pastFollowUpResponse.setHandledByEmployeeId(assignment.getEmployeeRegister().getEmployeeId());
        pastFollowUpResponse.setHandledByEmployeeName(assignment.getEmployeeRegister().getEmployeeName());
        pastFollowUpResponse.setWorkDescription(assignment.getWorkDescription());
        pastFollowUpResponse.setFollowUpDate(followUp.getFollowUpDate());
        pastFollowUpResponse.setStatus(followUp.getStatus());
        pastFollowUpResponse.setRemark(followUp.getRemark());
        pastFollowUpResponse.setOutcome(followUp.getOutCome());
      //  pastFollowUpResponse.setImg(followUp.getImg());
        String image = firebaseStorageService.generateSignedUrl(followUp.getImg());
        pastFollowUpResponse.setImg(followUp.getImg());

        return pastFollowUpResponse;
    }

    private void attachSignedUrls(AdvocateFollowUp followUp,AdvocateFollowUpResponse response) {

        if (followUp.getImg() != null) {
            response.setImg(
                    firebaseStorageService.generateSignedUrl(followUp.getImg())
            );
        }
    }
}
