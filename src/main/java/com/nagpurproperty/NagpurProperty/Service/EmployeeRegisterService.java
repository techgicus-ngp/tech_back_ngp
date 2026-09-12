
package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.EmployeeRegisterRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeAndHeadResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeRegisterResponse;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Exception.UnauthorizedException;
import com.nagpurproperty.NagpurProperty.Mapper.EmployeeRegisterMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class EmployeeRegisterService {

    private DepartmentRepository departmentRepository;

    private EmployeeRegisterRepository employeeRepository;

    private EmployeeRegisterMapper employeeMapper;

    private PasswordEncoder passwordEncoder;

    private RoleDao roleDao;

    private HeadRepository headRepository;

    private TaskRepository taskRepository;

    @Autowired
    public EmployeeRegisterService(DepartmentRepository departmentRepository, EmployeeRegisterRepository employeeRepository,
                                   EmployeeRegisterMapper employeeMapper,PasswordEncoder passwordEncoder,
                                   RoleDao roleDao,HeadRepository headRepository,TaskRepository taskRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.passwordEncoder = passwordEncoder;
        this.roleDao = roleDao;
        this.headRepository = headRepository;
        this.taskRepository = taskRepository;
    }


    public EmployeeRegisterResponse registerEmployee(Long departmentId, EmployeeRegisterRequest employeeRequest){

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with : "+departmentId+" is not found"));

        Role role = roleDao.findById("Employee").get();
        Set<Role> employeeRoles = new HashSet<>();
        employeeRoles.add(role);

        EmployeeRegister employee = employeeMapper.convertEmployeeRegisterRequestIntoEmployeeRegister(employeeRequest);
        employee.setDepartment(department);
        employee.setRole(employeeRoles);
        employee.setSalaryPerDay(
                employeeRequest.getSalaryPerMonth()
                        .divide(BigDecimal.valueOf(30),2, RoundingMode.HALF_UP)
        );
        employee.setEmployeeStatus(EmployeeStatus.WORKING);
        employee.setPassword(getEncodedPassword(employeeRequest.getPassword()));
        employee.setEmployeeZone(EmployeeZone.SAFE_ZONE);

        EmployeeRegister saveEmployee = employeeRepository.save(employee);

        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(saveEmployee);
        employeeResponse.setDepartmentName(department.getDepartmentName());

        return employeeResponse;
    }

    public String getEncodedPassword(String password) {
        return passwordEncoder.encode(password);
    }

//    public List<EmployeeRegisterResponse> getAllEmployee(Long currentUserId,String currentUserType){
//        if (currentUserType.equals("ADMIN") || currentUserType.equals("SuperAdmin")) {
//            List<EmployeeRegister> employees = employeeRepository.findAll();
//
//            List<EmployeeRegisterResponse> employeeResponses = employees.stream()
//                    .map(employee -> {
//                        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
//
//                        Department employeeDepartment = employee.getDepartment();
//
//                        employeeResponse.setDepartmentName(employeeDepartment.getDepartmentName());
//
//                        return employeeResponse;
//                    }).toList();
//
//            return employeeResponses;
//        } else if (currentUserType.equals("HEAD")) {
//            Head head = headRepository.findById(currentUserId)
//                    .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+currentUserId));
//
//            Department headDepartment = head.getDepartment();
//
//         List<EmployeeRegister> employeeRegisters = employeeRepository
//                 .findAllByDepartment_DepartmentId(headDepartment.getDepartmentId());
//
//            List<EmployeeRegisterResponse> employeeResponses = employeeRegisters.stream()
//                    .map(employee -> {
//                        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
//
//                        Department employeeDepartment = employee.getDepartment();
//
//                        employeeResponse.setDepartmentName(employeeDepartment.getDepartmentName());
//
//                        return employeeResponse;
//                    }).toList();
//
//            return employeeResponses;
//        }
//
//        throw new UnauthorizedException("User doesn't have permission to accees this data");
//    }

    public List<EmployeeRegisterResponse> getAllEmployee(Long currentUserId, String currentUserType) {

        if ("ADMIN".equals(currentUserType) || "SUPERADMIN".equals(currentUserType)) {

            return employeeRepository.findAll().stream()
                    .map(employee -> {
                        EmployeeRegisterResponse res =
                                employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
                        res.setDepartmentName(employee.getDepartment().getDepartmentName());
                        return res;
                    }).toList();
        }

        if ("HEAD".equals(currentUserType)) {

            Head head = headRepository.findById(currentUserId)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Head not found with id : " + currentUserId));

            Long deptId = head.getDepartment().getDepartmentId();

            return employeeRepository.findAllByDepartment_DepartmentId(deptId).stream()
                    .map(employee -> {
                        EmployeeRegisterResponse res =
                                employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
                        res.setDepartmentName(employee.getDepartment().getDepartmentName());
                        return res;
                    }).toList();
        }

        throw new UnauthorizedException("User doesn't have permission to access this data");
    }


    public List<EmployeeRegisterResponse> getAllEmployeeByDepartmentId(Long departmentId){
        List<EmployeeRegister> employees = employeeRepository.findAllByDepartment_DepartmentId(departmentId);

        List<EmployeeRegisterResponse> employeeResponses = employees.stream()
                .map(employee -> {
                    EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
                    return employeeResponse;
                }).toList();

        return employeeResponses;
    }


    public EmployeeRegisterResponse getEmployeeByEmpId(Long empId){
        EmployeeRegister employee = employeeRepository.findById(empId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee with id : "+empId+" is not found"));

        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
        employeeResponse.setDepartmentName(employee.getDepartment().getDepartmentName());

        return employeeResponse;
    }

    public EmployeeRegisterResponse updateEmployee(Long empId,EmployeeRegisterRequest employeeRequest,EmployeeStatus employeeStatus){

        EmployeeRegister employee = employeeRepository.findById(empId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee with id : "+empId+" is not found"));

        employee = updateEmployeeFromRequest(employeeRequest,employee);
        employee.setEmployeeStatus(employeeStatus);
        employee.setSalaryPerDay(
                employeeRequest.getSalaryPerMonth()
                        .divide(BigDecimal.valueOf(30),2, RoundingMode.HALF_UP)
        );

        EmployeeRegister saveEmployee = employeeRepository.save(employee);

        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(saveEmployee);

        return employeeResponse;
    }


    public EmployeeRegisterResponse updateEmployeeStatus(Long empId,EmployeeStatus employeeStatus){

        EmployeeRegister employee = employeeRepository.findById(empId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee with id : "+empId+" is not found"));

        employee.setEmployeeStatus(employeeStatus);

        EmployeeRegister saveEmployee = employeeRepository.save(employee);
        EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(saveEmployee);

        return employeeResponse;
    }

    public List<EmployeeRegisterResponse> getEmployeeListByEmployeeStatusAndDepartmentId(Long departmentId,EmployeeStatus employeeStatus){

        List<EmployeeRegister> employees = employeeRepository.findAllByDepartment_DepartmentIdAndEmployeeStatus(departmentId,employeeStatus);

        List<EmployeeRegisterResponse> employeeResponses = employees.stream()
                .map(employee -> {
                    EmployeeRegisterResponse employeeResponse = employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(employee);
                    return employeeResponse;
                }).toList();

        return employeeResponses;
    }


    public EmployeeRegister updateEmployeeFromRequest(EmployeeRegisterRequest request, EmployeeRegister employee) {
        employee.setEmployeeCode(request.getEmployeeCode());
        employee.setEmployeeName(request.getEmployeeName());
        employee.setEmailId(request.getEmailId());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setAddress(request.getAddress());
        employee.setGender(request.getGender());
        employee.setDesignation(request.getDesignation());
        employee.setDateOfJoining(request.getDateOfJoining());
        employee.setDateOfBirth(request.getDateOfBirth());
        employee.setSalaryPerMonth(request.getSalaryPerMonth());
        employee.setEmergencyContact(request.getEmergencyContact());
        employee.setAadharNumber(request.getAadharNumber());
        employee.setPanNumber(request.getPanNumber());
        employee.setBloodGroup(request.getBloodGroup());

        return employee;
    }


    public List<EmployeeAndHeadResponse> getHeadAndEmployeesByDepartmentId(Long departmentId,String currentUserRole){

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));

        if (currentUserRole.equals("ROLE_Admin") || currentUserRole.equals("ROLE_SuperAdmin")) {
            List<Head> heads = headRepository.findAllByDepartment(department);

            List<EmployeeAndHeadResponse> connectHeadAndEmployeeResponses = new ArrayList<>();

            List<EmployeeRegister> employees = employeeRepository.findAllByDepartment_DepartmentIdAndEmployeeStatus(departmentId,EmployeeStatus.WORKING);

            List<EmployeeAndHeadResponse> headResponses = heads.stream()
                    .map(head -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(head.getHeadId());
                        employeeAndHeadResponse.setEmployeeName(head.getName());
                        employeeAndHeadResponse.setPhoneNumber(head.getPhoneNumber());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.HEAD);
                        employeeAndHeadResponse.setEmail(head.getEmailId());
                        return employeeAndHeadResponse;
                    }).toList();

            List<EmployeeAndHeadResponse> employeeResponses = employees.stream()
                    .map(employeeRegister -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                        employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                        employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                        employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();


            connectHeadAndEmployeeResponses.addAll(headResponses);
            connectHeadAndEmployeeResponses.addAll(employeeResponses);

            return connectHeadAndEmployeeResponses;
        }
        if (currentUserRole.equals("ROLE_Head")){
            List<EmployeeRegister> employees = employeeRepository.findAllByDepartment_DepartmentIdAndEmployeeStatus(departmentId,EmployeeStatus.WORKING);

            List<EmployeeAndHeadResponse> employeeResponses = employees.stream()
                    .map(employeeRegister -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                        employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                        employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                        employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();
            return employeeResponses;
        }

        throw new UnauthorizedException("Access denied");
    }

    public List<EmployeeAndHeadResponse> getAllHeadAndEmployeeListAccordingEmployeeStatus(String currentUserRole,EmployeeStatus employeeStatus,Long currentUserId){
        if (currentUserRole.equals("ADMIN") || currentUserRole.equals("SUPERADMIN")){
            List<Head> heads = headRepository.findAllByEmployeeStatus(employeeStatus);

            List<EmployeeRegister> employeeRegisters = employeeRepository.findAllByEmployeeStatus(employeeStatus);

            List<EmployeeAndHeadResponse> connectHeadAndEmployeeResponses = new ArrayList<>();

            List<EmployeeAndHeadResponse> headResponses = heads.stream()
                    .map(head -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(head.getHeadId());
                        employeeAndHeadResponse.setEmployeeName(head.getName());
                        employeeAndHeadResponse.setEmail(head.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.HEAD);
                        employeeAndHeadResponse.setPhoneNumber(head.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();

            List<EmployeeAndHeadResponse> employeeResponses = employeeRegisters.stream()
                    .map(employeeRegister -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                        employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                        employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                        employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();

            connectHeadAndEmployeeResponses.addAll(headResponses);
            connectHeadAndEmployeeResponses.addAll(employeeResponses);

            return connectHeadAndEmployeeResponses;
        }
        if (currentUserRole.equals("HEAD")){

            Head head = headRepository.findById(currentUserId)
                    .orElseThrow(()-> new ResourceNotFoundException("Head is not found with id : "+currentUserId));

            List<EmployeeRegister> employeeRegisters = employeeRepository.findAllByDepartment_DepartmentIdAndEmployeeStatus(head.getDepartment().getDepartmentId(),employeeStatus);
            List<EmployeeAndHeadResponse> employeeResponses = employeeRegisters.stream()
                    .map(employeeRegister -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                        employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                        employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                        employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();

            return employeeResponses;
        }

        throw new UnauthorizedException("Access denied");
    }

    public List<EmployeeAndHeadResponse> getEligibleEmployeesAndHeadForTaskReassignmentInDepartment(Long departmentId, Long taskId, String currentUserRole){


        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Department with id : "+departmentId+" is not found"));


        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task is not not found with id : "+taskId));

        if (currentUserRole.equals("ADMIN")) {

            // Get all employee ids who have already been assigned this task
            Set<Long> alreadyAssignedEmployeeIds = task.getAssignments()
                    .stream()
                    .filter(a -> a.getAssigneeType().equals(AssigneeType.EMPLOYEE))
                    .map(TaskAssignment::getAssignedId)
                    .collect(Collectors.toSet());


            List<EmployeeRegister>eligibleEmployees;

            if (alreadyAssignedEmployeeIds.isEmpty()){
                eligibleEmployees = employeeRepository
                        .findAllByDepartment_DepartmentIdAndEmployeeStatus(departmentId,EmployeeStatus.WORKING);
            }
            else {
                // get all working employees in the department excluding already assigned ones
                eligibleEmployees = employeeRepository
                        .findAllByDepartment_DepartmentIdAndEmployeeStatusAndEmployeeIdNotIn(departmentId, EmployeeStatus.WORKING, alreadyAssignedEmployeeIds);
            }

            // convert EmployeeRegister into EmployeeAndHeadResponse
            List<EmployeeAndHeadResponse> employeeResponses = eligibleEmployees.stream()
                    .map(employeeRegister -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                        employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                        employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                        employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();

            // Get head ids who have already been assigned this task
            Set<Long> alreadyAssignedHeadIds = task.getAssignments()
                    .stream()
                    .filter(a -> a.getAssigneeType().equals(AssigneeType.HEAD))
                    .map(TaskAssignment::getAssignedId)
                    .collect(Collectors.toSet());

            List<Head> eligibleHeads;
            if (alreadyAssignedHeadIds.isEmpty()){
                eligibleHeads = headRepository.findAllByDepartmentAndEmployeeStatus(department,EmployeeStatus.WORKING);
            }else {
                // get all working heads in the department excluding already assigned ones
                eligibleHeads = headRepository
                        .findAllByDepartmentAndEmployeeStatusAndHeadIdNotIn(department, EmployeeStatus.WORKING, alreadyAssignedHeadIds);
            }

            // convert eligibleHead into EmployeeAndHeadResponse
            List<EmployeeAndHeadResponse> headResponses = eligibleHeads.stream()
                    .map(head -> {
                        EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                        employeeAndHeadResponse.setId(head.getHeadId());
                        employeeAndHeadResponse.setEmployeeName(head.getName());
                        employeeAndHeadResponse.setEmail(head.getEmailId());
                        employeeAndHeadResponse.setEmployeeType(AssigneeType.HEAD);
                        employeeAndHeadResponse.setPhoneNumber(head.getPhoneNumber());

                        return employeeAndHeadResponse;
                    }).toList();

            // concatinated the both employee and head list
            List<EmployeeAndHeadResponse> employeeAndHeadResponses = new ArrayList<>();
            employeeAndHeadResponses.addAll(employeeResponses);
            employeeAndHeadResponses.addAll(headResponses);

            return employeeAndHeadResponses;
        }

        // Get all employee ids who have already been assigned this task
        Set<Long> alreadyAssignedEmployeeIds = task.getAssignments()
                .stream()
                .filter(a -> a.getAssigneeType().equals(AssigneeType.EMPLOYEE))
                .map(TaskAssignment::getAssignedId)
                .collect(Collectors.toSet());

        // get all working employees in the department excluding already assigned ones
        List<EmployeeRegister> eligibleEmployees = employeeRepository
                .findAllByDepartment_DepartmentIdAndEmployeeStatusAndEmployeeIdNotIn(departmentId, EmployeeStatus.WORKING, alreadyAssignedEmployeeIds);


        // convert EmployeeRegister into EmployeeAndHeadResponse
        List<EmployeeAndHeadResponse> employeeResponses = eligibleEmployees.stream()
                .map(employeeRegister -> {
                    EmployeeAndHeadResponse employeeAndHeadResponse = new EmployeeAndHeadResponse();
                    employeeAndHeadResponse.setId(employeeRegister.getEmployeeId());
                    employeeAndHeadResponse.setEmployeeName(employeeRegister.getEmployeeName());
                    employeeAndHeadResponse.setEmail(employeeRegister.getEmailId());
                    employeeAndHeadResponse.setEmployeeType(AssigneeType.EMPLOYEE);
                    employeeAndHeadResponse.setPhoneNumber(employeeRegister.getPhoneNumber());

                    return employeeAndHeadResponse;
                }).toList();

        return employeeResponses;

    }

    public EmployeeRegisterResponse updateEmployeeZone(Long employeeId, EmployeeZone employeeZone){
        EmployeeRegister employeeRegister = employeeRepository.findById(employeeId)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+employeeId));

        employeeRegister.setEmployeeZone(employeeZone);

        EmployeeRegister saveEmployee =  employeeRepository.save(employeeRegister);

        EmployeeRegisterResponse employeeRegisterResponse =  employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(saveEmployee);

        return employeeRegisterResponse;
    }


    public List<EmployeeRegisterResponse> getAllWorkingEmployee(){
        List<EmployeeRegister> employeeRegisters = employeeRepository.findAllByEmployeeStatus(EmployeeStatus.WORKING);

        List<EmployeeRegisterResponse> employeeRegisterResponses = employeeRegisters.stream()
                .map(emp-> employeeMapper.convertEmployeeRegisterIntoEmployeeRegisterResponse(emp))
                .toList();

        return employeeRegisterResponses;


    }


}