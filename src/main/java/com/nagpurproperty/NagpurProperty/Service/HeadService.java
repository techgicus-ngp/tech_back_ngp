package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadRequest;
import com.nagpurproperty.NagpurProperty.DTO.HeadDto.HeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Entity.Head;
import com.nagpurproperty.NagpurProperty.Entity.Role;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.HeadMapper;
import com.nagpurproperty.NagpurProperty.Repository.DepartmentRepository;
import com.nagpurproperty.NagpurProperty.Repository.HeadRepository;
import com.nagpurproperty.NagpurProperty.Repository.RoleDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class HeadService {

        private RoleDao roleDao;

        private PasswordEncoder passwordEncoder;

        private HeadRepository headRepository;

        private DepartmentRepository departmentRepository;

        private HeadMapper headMapper;

    @Autowired
    public HeadService(RoleDao roleDao, PasswordEncoder passwordEncoder, HeadRepository headRepository,
                       DepartmentRepository departmentRepository,HeadMapper headMapper) {
        this.roleDao = roleDao;
        this.passwordEncoder = passwordEncoder;
        this.headRepository = headRepository;
        this.departmentRepository = departmentRepository;
        this.headMapper = headMapper;
    }

    public HeadResponse registerHeadInDepartment(Long departmentId, HeadRequest headRequest){
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));
        Long userEmailexit=  headRepository.existsByUserEmailInUserRole(headRequest.getEmailId());
        if(userEmailexit==1){
            throw new RuntimeException("Email AllReady exit");
        }
        Role role = roleDao.findById("Head").get();
        Set<Role> userRoles = new HashSet<>();
        userRoles.add(role);

        Head head = headMapper.convertHeadRequestIntoHead(headRequest);
        head.setDepartment(department);
        head.setRole(userRoles);
        head.setPassword(getEncodedPassword(headRequest.getPassword()));
        head.setEmployeeStatus(EmployeeStatus.WORKING);
        head.setEmployeeZone(EmployeeZone.SAFE_ZONE);

        Head saveHead = headRepository.save(head);

        HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(saveHead);

        return headResponse;
    }

    public String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }


    public List<HeadResponse> getHeadsByDepartmentId(Long departmentId){
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));

        List<Head> heads = headRepository.findAllByDepartment(department);

        List<HeadResponse> headResponses = heads.stream()
                .map(head -> {
                    HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(head);
                    return headResponse;
                }).toList();

        return headResponses;
    }

    public List<HeadResponse> getAllHead(){
        List<Head> heads = headRepository.findAll();

        List<HeadResponse> headResponses = heads.stream()
                .map(head -> {
                    HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(head);
                    return headResponse;
                }).toList();

        return headResponses;
    }

    public HeadResponse getHeadById(Long headId){
        Head head = headRepository.findById(headId)
                .orElseThrow(()-> new ResourceNotFoundException("Head with id : "+headId+" is not found"));

        HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(head);

        return headResponse;
    }


    public HeadResponse updateHeadById(Long headId,HeadRequest headRequest){
        Head head = headRepository.findById(headId)
                .orElseThrow(()-> new ResourceNotFoundException("Head with id : "+headId+" is not found"));

        head.setName(headRequest.getName());
        head.setEmailId(headRequest.getEmailId());
        head.setGender(headRequest.getGender());
        head.setPhoneNumber(headRequest.getPhoneNumber());

        Head saveHead = headRepository.save(head);

        HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(saveHead);

        return headResponse;
    }

    public String deleteHeadById(Long headId){
        Head head = headRepository.findById(headId)
                .orElseThrow(()-> new ResourceNotFoundException("Head with id : "+headId+" is not found"));

        headRepository.delete(head);

        return "Head delete succefully";
    }


    public HeadResponse updateHeadZone(Long headId,EmployeeZone employeeZone){
        Head head = headRepository.findById(headId)
                .orElseThrow(()-> new ResourceNotFoundException("Head is not found with id : "+headId));

        head.setEmployeeZone(employeeZone);

        Head saveHead = headRepository.save(head);

        HeadResponse headResponse = headMapper.convertHeadIntoHeadResponse(head);

        return headResponse;
    }

}