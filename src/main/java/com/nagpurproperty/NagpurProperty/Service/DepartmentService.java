package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.DepartmentRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

       private DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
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


     public List<DepartmentResponse> getAllDepartment(){
        List<Department> departments = departmentRepository.findAll();

        List<DepartmentResponse> departmentResponses = departments.stream()
                .map(department -> {
                    DepartmentResponse departmentResponse = new DepartmentResponse();
                    departmentResponse.setDepartmentId(department.getDepartmentId());
                    departmentResponse.setDepartmentName(department.getDepartmentName());

                    return departmentResponse;
                }).toList();

        return departmentResponses;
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