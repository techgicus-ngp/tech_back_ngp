package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto.AdvocateAssignmentResponse;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpRequest;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.AdvocateFollowUpResponse;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.PastFollowUpResponse;
import com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto.UpcomingFollowUpResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import com.nagpurproperty.NagpurProperty.Exception.AssignmentAlreadyCompletedException;
import com.nagpurproperty.NagpurProperty.Exception.FollowUpExistsException;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.AdvocateAssignmnetMapper;
import com.nagpurproperty.NagpurProperty.Mapper.AdvocateFollowUpMapper;
import com.nagpurproperty.NagpurProperty.Mapper.AdvocateMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.lang.module.ResolutionException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdvocateAssignmentService {

       public AdvocateRepository advocateRepository;
       private AdvocateMapper advocateMapper;
       private EmployeeRegisterRepository employeeRegisterRepository;
       private AdvocateAssignmentRepository advocateAssignmentRepository;
       private AdvocateFollowUpRepository advocateFollowUpRepository;
       private AdvocateAssignmnetMapper advocateAssignmnetMapper;
       private AdvocateFollowUpMapper advocateFollowUpMapper;
       private AssignmentHistoryRepository assignmentHistoryRepository;
       private FirebaseStorageService firebaseStorageService;
    //  private FileService fileService;

    @Autowired
    public AdvocateAssignmentService(AdvocateRepository advocateRepository, AdvocateMapper advocateMapper, EmployeeRegisterRepository employeeRegisterRepository, AdvocateAssignmentRepository advocateAssignmentRepository, AdvocateFollowUpRepository advocateFollowUpRepository, AdvocateAssignmnetMapper advocateAssignmnetMapper, AdvocateFollowUpMapper advocateFollowUpMapper, AssignmentHistoryRepository assignmentHistoryRepository, FirebaseStorageService firebaseStorageService) {
        this.advocateRepository = advocateRepository;
        this.advocateMapper = advocateMapper;
        this.employeeRegisterRepository = employeeRegisterRepository;
        this.advocateAssignmentRepository = advocateAssignmentRepository;
        this.advocateFollowUpRepository = advocateFollowUpRepository;
        this.advocateAssignmnetMapper = advocateAssignmnetMapper;
        this.advocateFollowUpMapper = advocateFollowUpMapper;
        this.assignmentHistoryRepository = assignmentHistoryRepository;
        this.firebaseStorageService = firebaseStorageService;
    }

    public AdvocateAssignmentResponse assignAdvocate(AdvocateAssignmentRequest request, MultipartFile img) throws IOException {
        Advocate advocate = advocateRepository.findById(request.getAdvocateId())
                .orElseThrow(()-> new ResolutionException("Advocate not found with id : "+request.getAdvocateId()));

        EmployeeRegister employee = employeeRegisterRepository.findById(request.getEmployeeId())
                .orElseThrow(()-> new ResolutionException("Employee not found with id : "+request.getEmployeeId()));


        AdvocateAssignment advocateAssignment = new AdvocateAssignment();
        advocateAssignment = setAdvocateFields(advocateAssignment,
                employee,advocate, request.getWorkDescription(),LocalDate.now(),WorkStatus.PENDING);

        String uploadUrl =null;

        if (img !=null && !img.isEmpty()){
             uploadUrl = firebaseStorageService.uploadFile(img);
        }

        advocateAssignment.setImg(uploadUrl);

        advocateAssignmentRepository.save(advocateAssignment);

        EmployeeRegister getAssignmentEmployee = advocateAssignment.getEmployeeRegister();
        Advocate getAssignmentAdvocate = advocateAssignment.getAdvocate();

        AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(advocateAssignment);
        advocateAssignmentResponse =  setEmpAndAdvocate(advocateAssignmentResponse,getAssignmentEmployee,getAssignmentAdvocate);
        advocateAssignmentResponse.setImg(firebaseStorageService.attachSignedUrls(advocateAssignment.getImg()));

      return advocateAssignmentResponse;
    }

    // filter by work status -> PENDING, IN_PROGRESS, COMPLETED
    // if status is null it mean -> ALL advocate Assignment
    public Page<AdvocateAssignmentResponse> getAllAdvocateAssignmentByFilter(WorkStatus status,
                                                                             int page,
                                                                             int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("assignedDate").descending());

        Page<AdvocateAssignment> advocateAssignments;

        if (status == null){
             advocateAssignments = advocateAssignmentRepository.findAll(pageable);
        }
        else{
            advocateAssignments = advocateAssignmentRepository.findAllByStatus(status,pageable);
        }

        // Convert Page<Entity> → Page<Response> using map()
        return advocateAssignments.map(this::convertAdvocateAssignmentToResponse);

    }


    public AdvocateAssignmentResponse getAdvocateAssignmentById(Long advocateAssignmentId){
      AdvocateAssignment advocateAssignment = advocateAssignmentRepository.findById(advocateAssignmentId)
              .orElseThrow(()-> new ResourceNotFoundException("Advocate Assignment not found with id  : "+advocateAssignmentId));


      EmployeeRegister employee = advocateAssignment.getEmployeeRegister();
      Advocate advocate = advocateAssignment.getAdvocate();

      AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(advocateAssignment);
      advocateAssignmentResponse = setEmpAndAdvocate(advocateAssignmentResponse,employee,advocate);
      advocateAssignmentResponse.setImg(firebaseStorageService.attachSignedUrls(advocateAssignment.getImg()));
      return advocateAssignmentResponse;
    }


    public AdvocateAssignmentResponse updateAdvocateAssignmentById(Long advocateAssignmentId,String workDescription,MultipartFile img) throws IOException {
        AdvocateAssignment advocateAssignment = advocateAssignmentRepository.findById(advocateAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate Assignment not found with id  : "+advocateAssignmentId));

         advocateAssignment.setWorkDescription(workDescription);
        // advocateAssignment.setStatus(status);

        String uploadUrl =null;

        if (img !=null && !img.isEmpty()){
             uploadUrl = firebaseStorageService.uploadFile(img);
        }

        advocateAssignment.setImg(uploadUrl);

        advocateAssignmentRepository.save(advocateAssignment);

        EmployeeRegister employee = advocateAssignment.getEmployeeRegister();
        Advocate advocate = advocateAssignment.getAdvocate();

        AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(advocateAssignment);
         advocateAssignmentResponse = setEmpAndAdvocate(advocateAssignmentResponse,employee,advocate);
        advocateAssignmentResponse.setImg(advocateAssignment.getImg());
        return advocateAssignmentResponse;
    }


    public String deleteAdvocateAssignment(Long advocateAssignmentId){
        AdvocateAssignment advocateAssignment = advocateAssignmentRepository.findById(advocateAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate Assignment not found with id  : "+advocateAssignmentId));

         Long assignmentFollowUpCount = advocateFollowUpRepository.countAssignmentFollowUp(advocateAssignment);

         if (assignmentFollowUpCount>= 1){
             throw new FollowUpExistsException("Cannot delete assignment. Follow-ups exist for this assignment.");
         }

         firebaseStorageService.deleteFile(advocateAssignment.getImg());
         advocateAssignmentRepository.delete(advocateAssignment);

         return "Advocate Assignment delete successfully.";
    }


    // fetch all assignment given to employee according status
    // if status is null then all
    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByEmployee(Long employeeId,WorkStatus workStatus,int page, int size){

         EmployeeRegister employeeRegister = employeeRegisterRepository.findById(employeeId)
                 .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+employeeId));

        Pageable pageable = PageRequest.of(page, size, Sort.by("assignedDate").descending());

         Page<AdvocateAssignment> advocateAssignments;

         if(workStatus == null) {
              advocateAssignments = advocateAssignmentRepository.findAllByEmployeeRegister(employeeRegister,pageable);
         }
         else{
             advocateAssignments = advocateAssignmentRepository.findAllByEmployeeRegisterAndStatus(employeeRegister,workStatus,pageable);
         }

        return advocateAssignments.map(this::convertAdvocateAssignmentToResponse);
    }


    // fetch all assignment given to advocate according status
    //    // if status is null then all
    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByAdvocate(Long advocateId,WorkStatus status,int page,int size){
        Advocate advocate = advocateRepository.findById(advocateId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate not found with id : "+advocateId));


        Pageable pageable = PageRequest.of(page, size, Sort.by("assignedDate").descending());

        Page<AdvocateAssignment> advocateAssignments;

        if(status == null) {
            advocateAssignments = advocateAssignmentRepository.findAllByAdvocate(advocate,pageable);
        }
        else{
            advocateAssignments = advocateAssignmentRepository.findAllByAdvocateAndStatus(advocate,status,pageable);
        }

        return advocateAssignments.map(this::convertAdvocateAssignmentToResponse);

    }

    public Page<AdvocateAssignmentResponse> getAdvocateAssignmentByEmployeeAndAdvocate(Long employeeId,Long advocateId,WorkStatus status,int page,int size){
        EmployeeRegister employee = employeeRegisterRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+employeeId));

        Advocate advocate = advocateRepository.findById(advocateId)
                .orElseThrow(()-> new ResourceNotFoundException("Advocate not found with id : "+advocateId));

        Pageable pageable = PageRequest.of(page, size, Sort.by("assignedDate").descending());

        Page<AdvocateAssignment> advocateAssignments;

        if (status == null){
            advocateAssignments = advocateAssignmentRepository.findAllByEmployeeRegisterAndAdvocate(employee,advocate,pageable);
        }
        else{
            advocateAssignments = advocateAssignmentRepository.findAllByEmployeeRegisterAndAdvocateAndStatus(employee,advocate,status,pageable);
        }

        return advocateAssignments.map(this::convertAdvocateAssignmentToResponse);

    }





//     @Transactional
//     public AdvocateAssignmentResponse reassignAdvocate(Long assignmentId,Long newAdvocateId,String reason){
//
//        AdvocateAssignment assignment = advocateAssignmentRepository.findById(assignmentId)
//                .orElseThrow(()-> new ResourceNotFoundException("Assignment not found with id : "+assignmentId));
//
//        if (assignment.getStatus().equals(WorkStatus.COMPLETED)){
//            throw new AssignmentAlreadyCompletedException("Assignment is already complete.So, you can not reassign to other advocate.");
//        }
//
//        Advocate newAdvocate = advocateRepository.findById(newAdvocateId)
//                .orElseThrow(()-> new ResourceNotFoundException("Advocate not found with id : "+newAdvocateId));
//
//        Advocate oldAdvocate = assignment.getAdvocate();
//
//         //save assignment history
//         AssignmentHistory assignmentHistory = new AssignmentHistory();
//         assignmentHistory.setNewAdvocate(newAdvocate);
//         assignmentHistory.setOldAdvocate(oldAdvocate);
//         assignmentHistory.setReason(reason);
//         assignmentHistory.setChangedOn(LocalDate.now());
//         assignmentHistory.setAssignment(assignment);
//
//        assignmentHistoryRepository.save(assignmentHistory);
//
//        assignment.setAdvocate(newAdvocate);
//
//        advocateAssignmentRepository.save(assignment);
//
//        AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(assignment);
//        advocateAssignmentResponse = setEmpAndAdvocate(advocateAssignmentResponse,assignment.getEmployeeRegister(),assignment.getAdvocate());
//
//        return advocateAssignmentResponse;
//     }


    @Transactional
    public AdvocateAssignmentResponse reassignEmployee(Long assignmentId,Long newEmployeeId,String reason){

        AdvocateAssignment assignment = advocateAssignmentRepository.findById(assignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Assignment not found with id : "+assignmentId));

        if (assignment.getStatus().equals(WorkStatus.COMPLETED)){
            throw new AssignmentAlreadyCompletedException("Assignment is already complete.So, you can not reassign to other advocate.");
        }

        EmployeeRegister newEmployee = employeeRegisterRepository.findById(newEmployeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+newEmployeeId));

        EmployeeRegister oldEmployee = assignment.getEmployeeRegister();

        //save assignment history
        AssignmentHistory assignmentHistory = new AssignmentHistory();
        assignmentHistory.setNewEmployee(newEmployee);
        assignmentHistory.setOldEmployee(oldEmployee);
        assignmentHistory.setReason(reason);
        assignmentHistory.setChangedOn(LocalDate.now());
        assignmentHistory.setAssignment(assignment);

        assignmentHistoryRepository.save(assignmentHistory);

        assignment.setEmployeeRegister(newEmployee);

        advocateAssignmentRepository.save(assignment);

        AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(assignment);
        advocateAssignmentResponse = setEmpAndAdvocate(advocateAssignmentResponse,assignment.getEmployeeRegister(),assignment.getAdvocate());
        advocateAssignmentResponse.setImg(assignment.getImg());
        return advocateAssignmentResponse;
    }





    private AdvocateAssignmentResponse setEmpAndAdvocate(AdvocateAssignmentResponse advocateAssignmentResponse, EmployeeRegister employee, Advocate advocate){
        advocateAssignmentResponse.setEmployeeId(employee.getEmployeeId());
        advocateAssignmentResponse.setEmployeeName(employee.getEmployeeName());
        advocateAssignmentResponse.setAdvocateId(advocate.getAdvocateId());
        advocateAssignmentResponse.setAdvocateName(advocate.getAdvocateName());

        return advocateAssignmentResponse;
    }

    private AdvocateAssignment setAdvocateFields(AdvocateAssignment advocateAssignment,
                                                 EmployeeRegister employee,
                                                 Advocate advocate, String workDescription,LocalDate assignDate,WorkStatus status){

        advocateAssignment.setEmployeeRegister(employee);
        advocateAssignment.setAdvocate(advocate);
        advocateAssignment.setWorkDescription(workDescription);
        advocateAssignment.setStatus(status);
        advocateAssignment.setAssignedDate(assignDate);

        return advocateAssignment;
    }

    private List<AdvocateAssignmentResponse> convertAdvocateAssignmentListToResponseList(List<AdvocateAssignment> advocateAssignments,
                                                                                         List<AdvocateAssignmentResponse> advocateAssignmentResponses){
      advocateAssignmentResponses =  advocateAssignments.stream()
                .map(advocateAssignment -> {
                    AdvocateAssignmentResponse advocateAssignmentResponse = advocateAssignmnetMapper.convertEntityToResponse(advocateAssignment);
                    advocateAssignmentResponse = setEmpAndAdvocate(advocateAssignmentResponse,advocateAssignment.getEmployeeRegister(),advocateAssignment.getAdvocate());
                    return advocateAssignmentResponse;
                }).toList();

     return advocateAssignmentResponses;
    }


    private AdvocateAssignmentResponse convertAdvocateAssignmentToResponse(AdvocateAssignment assignment) {
        AdvocateAssignmentResponse response = advocateAssignmnetMapper.convertEntityToResponse(assignment);
        response = setEmpAndAdvocate(response,assignment.getEmployeeRegister(),assignment.getAdvocate());
        response.setImg(firebaseStorageService.attachSignedUrls(assignment.getImg()));
        return response;
    }







}
