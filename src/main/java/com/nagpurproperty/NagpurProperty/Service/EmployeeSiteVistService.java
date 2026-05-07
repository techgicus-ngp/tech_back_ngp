package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.EmployeeSiteVisitDto.EmployeeSiteVisitRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.EmployeeSiteVisitDto.EmployeeSiteVisitResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeRegister;
import com.nagpurproperty.NagpurProperty.Entity.EmployeeSiteVist;
import com.nagpurproperty.NagpurProperty.Repository.EmployeeRegisterRepository;
import com.nagpurproperty.NagpurProperty.Repository.EmployeeSiteVisitRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class EmployeeSiteVistService {

    @Autowired
    private EmployeeSiteVisitRepo employeeSiteVisitRepo;


    @Autowired
    private EmployeeRegisterRepository employeeRegisterRepository;
    @Autowired
    private FirebaseStorageService firebaseStorageService;



    private EmployeeSiteVisitResponseDto mapToDto(
            EmployeeSiteVist visit) {

        EmployeeSiteVisitResponseDto dto =
                new EmployeeSiteVisitResponseDto();

        dto.setEmpSiteVistId(visit.getEmpSiteVistId());

        dto.setSiteName(visit.getSiteName());

        dto.setSiteImg(
                firebaseStorageService.attachSignedUrls(
                        visit.getSiteImg()));

        dto.setRemark(visit.getRemark());

        dto.setDate(visit.getDate());

        dto.setTime(visit.getTime());

        dto.setEmployeeId(
                visit.getEmployeeRegister().getEmployeeId());

        dto.setEmployeeName(
                visit.getEmployeeRegister().getEmployeeName());

        return dto;
    }

    public EmployeeSiteVisitResponseDto createVisit(
            EmployeeSiteVisitRequestDto dto,
            MultipartFile siteImg) throws IOException {

        EmployeeRegister employeeRegister =
                employeeRegisterRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee Not Found"));

        String imageUrl =
                firebaseStorageService.uploadFile(siteImg);

        EmployeeSiteVist employeeSiteVist =
                new EmployeeSiteVist();

        employeeSiteVist.setSiteName(dto.getSiteName());

        employeeSiteVist.setSiteImg(imageUrl);

        employeeSiteVist.setRemark(dto.getRemark());

        employeeSiteVist.setDate(LocalDate.now());

        employeeSiteVist.setTime(LocalTime.now());

        employeeSiteVist.setEmployeeRegister(employeeRegister);

        EmployeeSiteVist saved =
                employeeSiteVisitRepo.save(employeeSiteVist);

        return mapToDto(saved);
    }

    public List<EmployeeSiteVisitResponseDto> getAllData() {

        return employeeSiteVisitRepo.findAll()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    public EmployeeSiteVisitResponseDto getVisitById(Long id) {

        EmployeeSiteVist Vist=employeeSiteVisitRepo.findById(id).
                orElseThrow(()-> new RuntimeException("Id is not Found"));

        return mapToDto(Vist);
    }

    public String deleteVisit(Long id) {

        EmployeeSiteVist visit =
                employeeSiteVisitRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Visit Not Found"));

        employeeSiteVisitRepo.delete(visit);

        return "Visit Deleted Successfully";
    }

    public EmployeeSiteVisitResponseDto updateVisit(

            Long id,
            EmployeeSiteVisitRequestDto dto,
            MultipartFile siteImg) throws IOException {

        EmployeeSiteVist visit =
                employeeSiteVisitRepo.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Visit Not Found"));

        EmployeeRegister employeeRegister =
                employeeRegisterRepository
                        .findById(dto.getEmployeeId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee Not Found"));

        visit.setSiteName(dto.getSiteName());

        visit.setRemark(dto.getRemark());

        if (siteImg != null && !siteImg.isEmpty()) {

            String imageUrl =
                    firebaseStorageService
                            .uploadFile(siteImg);

            visit.setSiteImg(imageUrl);
        }

        visit.setEmployeeRegister(employeeRegister);

        EmployeeSiteVist updated =
                employeeSiteVisitRepo.save(visit);

        return mapToDto(updated);
    }

    public List<EmployeeSiteVisitResponseDto>
    getVisitsByEmployeeId(Long employeeId) {

        List<EmployeeSiteVist> visits =
                employeeSiteVisitRepo
                        .findByEmployeeRegisterEmployeeId(employeeId);

        return visits.stream()
                .map(this::mapToDto)
                .toList();
    }
}
