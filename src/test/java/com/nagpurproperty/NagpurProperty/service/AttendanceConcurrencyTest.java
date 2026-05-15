package com.nagpurproperty.NagpurProperty.service;

import com.nagpurproperty.NagpurProperty.Entity.Department;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceStatus;
import com.nagpurproperty.NagpurProperty.Exception.DuplicateRecordException;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.Service.EmployeeAttendanceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest                  // loads full Spring context
@ActiveProfiles("test")          // uses application-test.properties
public class AttendanceConcurrencyTest {

           @Autowired
           private EmployeeAttendanceService attendanceService;

           @Autowired
           private EmployeeAttendanceRepository employeeAttendanceRepository;

           @Autowired
           private AttendanceSessionRepository attendanceSessionRepository;

           @Autowired
           private TrackingSessionRepository trackingSessionRepository;

    @Autowired
    private EmployeeRegisterRepository employeeRegisterRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // -------------------------------------------------------
    // Step 4a — Clean DB before each test
    // -------------------------------------------------------
    @BeforeEach
    void cleanUp() {
        trackingSessionRepository.deleteAll();;
        employeeAttendanceRepository.deleteAll();
        attendanceSessionRepository.deleteAll();

        employeeRegisterRepository.deleteAll();;
        departmentRepository.deleteAll();

        // clean in correct order (child first, then parent)
    }

    // -------------------------------------------------------
    // Step 4b — Test 1: Same employee hitting API twice simultaneously
    // -------------------------------------------------------
    @Test
    void sameEmployee_marksTwice_onlyOneSucceeds() throws InterruptedException {

        // -------------------------------------------------
        // Create Department
        // -------------------------------------------------
        Department department = new Department();
        department.setDepartmentName("IT");

        department = departmentRepository.save(department);

        //We are simulating 5 users hitting the API at the same time
        //All 5 are the SAME employee (id = 1)
         // make sure this employee exists in test DB
        EmployeeRegister employee = new EmployeeRegister();
        employee.setEmployeeName("Emp " + 1);
        employee.setEmailId("emp" + 1 + "@test.com");
        employee.setDepartment(department);

        EmployeeRegister saved =
                employeeRegisterRepository.save(employee);

        Long employeeId = saved.getEmployeeId();
        int threadCount = 5;


        //Creates 5 threads
        //Like hiring 5 workers to do same job simultaneously
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);


        //makes ALL threads wait and fire at EXACT same moment
        //without this → not a real concurrency test
        //Creates a countdown starting at 5
        //Like a race starting gun
        //Nobody starts until count reaches 0
        CountDownLatch latch = new CountDownLatch(threadCount); // forces all threads to fire at once

        List<String> results = Collections.synchronizedList(new ArrayList<>());
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                latch.countDown();      // each thread signals ready
                try {
                    latch.await();   // all threads wait here until count = 0, then ALL fire together

                    //Thread 1 → countDown() → count = 4 → wait
                    //Thread 2 → countDown() → count = 3 → wait
                    //Thread 3 → countDown() → count = 2 → wait
                    //Thread 4 → countDown() → count = 1 → wait
                    //Thread 5 → countDown() → count = 0 → ALL FIRE TOGETHER 🔥

                    attendanceService.selfMarkAttendance(employeeId, AttendanceStatus.PRESENT);
                    results.add("SUCCESS");   // if no exception → SUCCESS
                } catch (DuplicateRecordException e) {
                    results.add("DUPLICATE");  // if duplicate → DUPLICATE
                } catch (Exception e) {
                    results.add("ERROR: " + e.getMessage()); // anything else → ERROR
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);

        // ---- Print results so you can see what happened ----
        System.out.println("=== Test 1 Results ===");
        results.forEach(System.out::println);

        long success   = results.stream().filter(r -> r.equals("SUCCESS")).count();
        long duplicate = results.stream().filter(r -> r.equals("DUPLICATE")).count();
        long error     = results.stream().filter(r -> r.startsWith("ERROR")).count();

        System.out.println("SUCCESS:   " + success);
        System.out.println("DUPLICATE: " + duplicate);
        System.out.println("ERROR:     " + error);

        // ---- Assertions ----
        assertEquals(1, success,              "Only 1 attendance should be marked");
        assertEquals(threadCount - 1, duplicate, "Rest should get duplicate error");
        assertEquals(0, error,                "No unexpected errors allowed");
    }

    // -------------------------------------------------------
    // Step 4c — Test 2: Many employees, same dept, same time
    //           Only 1 session should be created
    // -------------------------------------------------------
    @Test
    void multipleEmployees_sameDept_onlyOneSessionCreated() throws InterruptedException {

        // -------------------------------------------------
        // Create Department
        // -------------------------------------------------
        Department department = new Department();
        department.setDepartmentName("IT");

        department = departmentRepository.save(department);


        // -------------------------------------------------
        // Create Employees Dynamically
        // -------------------------------------------------
        List<Long> employeeIds = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {

            EmployeeRegister employee =
                    new EmployeeRegister();

            employee.setEmployeeName("Emp " + i);
            employee.setEmailId("emp" + i + "@test.com");
            employee.setDepartment(department);

            EmployeeRegister saved =
                    employeeRegisterRepository.save(employee);

            employeeIds.add(saved.getEmployeeId());
        }

        employeeRegisterRepository.flush();

        // -------------------------------------------------
        // Concurrency Setup
        // -------------------------------------------------

        int threadCount = employeeIds.size();

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        CountDownLatch latch = new CountDownLatch(threadCount);
        List<String> results = Collections.synchronizedList(new ArrayList<>());
        for (Long empId : employeeIds) {
            executor.submit(() -> {
                latch.countDown();
                try {
                    latch.await();
                    attendanceService.selfMarkAttendance(empId, AttendanceStatus.PRESENT);
                    results.add("SUCCESS");
                } catch (Exception e) {
                    results.add("ERROR: " + e.getMessage());
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(30, TimeUnit.SECONDS);

        System.out.println("=== Test 2 Results ===");
        results.forEach(System.out::println);

        // -------------------------------------------------
        // Verify Database State
        // -------------------------------------------------

        long sessionCount =
                attendanceSessionRepository
                        .countByAttendanceDateAndDepartment_DepartmentId(
                                LocalDate.now(),
                                department.getDepartmentId()
                        );
        long attendanceCount =
                employeeAttendanceRepository.count();


        System.out.println("Sessions created:    " + sessionCount);
        System.out.println("Attendance records:  " + attendanceCount);

        // -------------------------------------------------
        // Assertions
        // -------------------------------------------------

        assertEquals(
                1,
                sessionCount,
                "Only 1 session should exist"
        );

        assertEquals(
                threadCount,
                attendanceCount,
                "Each employee should have 1 attendance"
        );
    }

}
