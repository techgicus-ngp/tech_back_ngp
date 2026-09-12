package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.DepartmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Entity.Head;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Exception.UnauthorizedException;
import com.nagpurproperty.NagpurProperty.Repository.DepartmentRepository;
import com.nagpurproperty.NagpurProperty.Repository.HeadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

       private DepartmentRepository departmentRepository;
       private HeadRepository headRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository, HeadRepository headRepository) {
        this.departmentRepository = departmentRepository;
        this.headRepository = headRepository;
    }

    public DepartmentResponse createDepartment(DepartmentRequest departmentRequest){

         Department department = new Department();
         department.setDepartmentName(departmentRequest.getDepartmentName());

         Department saveDepartment = departmentRepository.save(department);

         DepartmentResponse departmentResponse = new DepartmentResponse();
         departmentResponse.setDepartmentId(saveDepartment.getDepartmentId());
         departmentResponse.setDepartmentName(saveDepartment.getDepartmentName());

         return departmentResponse;
     }


//     public List<DepartmentResponse> getAllDepartment(String currentUserRole,Long currentUserId){
//
//        if(currentUserRole.equals("ADMIN")|| currentUserRole.equals("SUPER_ADMIN")) {
//            List<Department> departments = departmentRepository.findAll();
//
//            List<DepartmentResponse> departmentResponses = departments.stream()
//                    .map(department -> {
//                        DepartmentResponse departmentResponse = new DepartmentResponse();
//                        departmentResponse.setDepartmentId(department.getDepartmentId());
//                        departmentResponse.setDepartmentName(department.getDepartmentName());
//
//                        return departmentResponse;
//                    }).toList();
//
//            return departmentResponses;
//        } else if (currentUserRole.equals("HEAD")) {
//            Head head = headRepository.findById(currentUserId)
//                    .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+currentUserId));
//
//            Department currentHeadDeaprtment = head.getDepartment();
//
//            DepartmentResponse departmentResponse = new DepartmentResponse();
//            departmentResponse.setDepartmentId(currentHeadDeaprtment.getDepartmentId());
//            departmentResponse.setDepartmentName(currentHeadDeaprtment.getDepartmentName());
//
//            return List.of(departmentResponse);
//        }
//
//        throw new UnauthorizedException("Get all department only access by head and admin");
//     }

    public List<DepartmentResponse> getAllDepartment(String currentUserRole, Long currentUserId) {

        if ("ADMIN".equals(currentUserRole) || "SUPERADMIN".equals(currentUserRole)) {
            return departmentRepository.findAll()
                    .stream()
                    .map(department -> {
                        DepartmentResponse response = new DepartmentResponse();
                        response.setDepartmentId(department.getDepartmentId());
                        response.setDepartmentName(department.getDepartmentName());
                        return response;
                    })
                    .toList();
        }

        if ("HEAD".equals(currentUserRole)) {
            Head head = headRepository.findById(currentUserId)
                    .orElseThrow(() -> new ResourceNotFoundException("Head not found with id : " + currentUserId));

            Department department = head.getDepartment();

            DepartmentResponse response = new DepartmentResponse();
            response.setDepartmentId(department.getDepartmentId());
            response.setDepartmentName(department.getDepartmentName());

            return List.of(response);
        }

        throw new UnauthorizedException("Get all department only access by super admin, admin and head");
    }


    public DepartmentResponse getDepartmentById(Long departmentId){
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));

        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setDepartmentId(department.getDepartmentId());
        departmentResponse.setDepartmentName(department.getDepartmentName());

        return departmentResponse;
     }

     public DepartmentResponse updateDepartment(Long departmentId,DepartmentRequest departmentRequest){

         Department department = departmentRepository.findById(departmentId)
                 .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));

         department.setDepartmentName(departmentRequest.getDepartmentName());

        Department saveDepartment = departmentRepository.save(department);

        DepartmentResponse departmentResponse = new DepartmentResponse();
        departmentResponse.setDepartmentId(saveDepartment.getDepartmentId());
        departmentResponse.setDepartmentName(saveDepartment.getDepartmentName());

        return departmentResponse;

     }
}