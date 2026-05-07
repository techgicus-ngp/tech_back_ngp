package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.EmployeeSiteVisitDto.EmployeeSiteVisitRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.EmployeeSiteVisitDto.EmployeeSiteVisitResponseDto;
import com.nagpurproperty.NagpurProperty.Service.EmployeeSiteVistService;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/siteVisit")
@PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee','Head')")
public class EmployeeSiteVistController {

    @Autowired
    private EmployeeSiteVistService employeeSiteVistService;


    @PostMapping(value = "/create", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public EmployeeSiteVisitResponseDto createVisit(
            @RequestPart("data")
            EmployeeSiteVisitRequestDto dto,

            @RequestPart("siteImg")
            MultipartFile siteImg) throws IOException {

        return employeeSiteVistService.createVisit(dto, siteImg);
    }

    @GetMapping("/All")
    public List<EmployeeSiteVisitResponseDto> getAllData(){

        return employeeSiteVistService.  getAllData();
    }

    @GetMapping("/get/{id}")
    public EmployeeSiteVisitResponseDto getVisitById(
            @PathVariable Long id) {

        return employeeSiteVistService.getVisitById(id);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteVisit(@PathVariable Long id) {

        return employeeSiteVistService.deleteVisit(id);
    }

    @PutMapping(
            value = "/update/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public EmployeeSiteVisitResponseDto updateVisit(

            @PathVariable Long id,

            @RequestPart("data")
            EmployeeSiteVisitRequestDto dto,

            @RequestPart(value = "siteImg",
                    required = false)
            MultipartFile siteImg) throws IOException {

        return employeeSiteVistService
                .updateVisit(id, dto, siteImg);
    }


    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSiteVisitResponseDto>
    getVisitsByEmployeeId(
            @PathVariable Long employeeId) {

        return employeeSiteVistService
                .getVisitsByEmployeeId(employeeId);
    }
}
