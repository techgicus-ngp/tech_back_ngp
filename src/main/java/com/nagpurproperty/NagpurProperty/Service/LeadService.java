//package com.nagpurproperty.NagpurProperty.Service;
//
//import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.LeadLogResponseDto;
//import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.LeadResquestDto;
//import com.nagpurproperty.NagpurProperty.Entity.Lead;
//import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
//import com.nagpurproperty.NagpurProperty.Entity.Project;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
//import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
//import com.nagpurproperty.NagpurProperty.Mapper.LeadMapper;
//import com.nagpurproperty.NagpurProperty.Repository.LeadLogRespository;
//import com.nagpurproperty.NagpurProperty.Repository.LeadRespository;
//import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
//import com.nagpurproperty.NagpurProperty.quartz.QuartzSchedulerService;
//import jakarta.persistence.EntityNotFoundException;
//import org.quartz.SchedulerException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//
//
//
//@Service
//public class LeadService {
//    @Autowired
//    private LeadRespository leadRespository;
//
//    @Autowired
//    private LeadLogRespository leadLogRespository;
//    @Autowired
//    private QuartzSchedulerService quartzSchedulerService;
//    @Autowired
//    private ProjectRepository projectRepository;
//    @Autowired
//    private LeadMapper leadMapper;
//
//    @Autowired
//    private NotificationService notificationService;
//
//    public Lead createlead(LeadResquestDto dto, Long currentUserId,String currentUserRole) {
//        Project project = projectRepository.findById(dto.getProjectId())
//                .orElseThrow(() -> new RuntimeException("Project not found"));
//
//        Lead lead = new Lead();
//        lead.setName(dto.getName());
//        lead.setPhone(dto.getPhone());
//        lead.setCity(dto.getCity());
//        lead.setDate(dto.getDate());
//        lead.setArea(dto.getArea());
//        lead.setBudget(dto.getBudget());
//        lead.setExecutedName(dto.getExecutedName());
//        lead.setStatus(dto.getStatus());
//        lead.setLeadStatus(dto.getLeadStatus());
//        lead.setRemark(dto.getRemark());
//        lead.setSiteName(dto.getSiteName());
//        lead.setProject(project);
//        lead.setSocialMediaName(dto.getSocialMediaName());
//
//
//        LeadCreatorType leadCreatorType = LeadCreatorType.valueOf(currentUserRole);
//
//        lead.setCreatorId(currentUserId);
//        lead.setCreatorType(leadCreatorType);
//
//        return leadRespository.save(lead);
//    }
//
//
////    public Lead addLogsToLead(Long id, List<LeadLog> leadLogs) {
////        Lead lead = leadRespository.findById(id)
////                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
////        // Set the lead for each LeadLog
////        for (LeadLog log : leadLogs) {
////            log.setLead(lead); // Ensure Lead is set in each log
////        }
////        // Add the logs to the lead
////        lead.getLeadLogs().addAll(leadLogs);
////        // Update the lead's status based on the latest LeadLog status
////        if (!leadLogs.isEmpty()) {
////            LeadLog latestLog = leadLogs.get(leadLogs.size() - 1); // Get the latest added log
////            lead.setStatus(latestLog.getLead().getStatus()); // Update the lead status
////            lead.setRemark(latestLog.getRemark());
////        }
////        // Save the lead and the logs
////        leadLogRespository.saveAll(leadLogs);
////        return lead; // Return the updated lead
////    }
//
//
////    public Lead addLogsToLead(Long id, List<LeadLog> leadLogs) {
////        Lead lead = leadRespository.findById(id)
////                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
////        // Set the lead for each LeadLog
////        for (LeadLog log : leadLogs) {
////
////            log.setLead(lead); // Ensure Lead is set in each log
////
////            try {
////                quartzSchedulerService.scheduleFollowUpJob(
////                        lead.getId(),
////                        lead.getName(),
////                        lead.getCreatorId(),
////                        lead.getCreatorType().toString(),
////                        log.getNextFollowUpDateTime(),
////                        log.getNextFollowUpType()
////
////                );
////            } catch (SchedulerException e) {
////                throw new RuntimeException(e);
////            }
////        }
////        // Add the logs to the lead
////        lead.getLeadLogs().addAll(leadLogs);
////        // Update the lead's status based on the latest LeadLog status
////        if (!leadLogs.isEmpty()) {
////            LeadLog latestLog = leadLogs.get(leadLogs.size() - 1); // Get the latest added log
////            lead.setStatus(latestLog.getLead().getStatus()); // Update the lead status
////            lead.setRemark(latestLog.getRemark());
////        }
////        // Save the lead and the logs
////        leadLogRespository.saveAll(leadLogs);
////
////
////
////        return lead; // Return the updated lead
////    }
//
//
//    @Transactional
//    public Lead addLogsToLead(Long id, LeadLog leadLogs) {
//        Lead lead = leadRespository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
//        lead.setStatus(leadLogs.getStatus());
//        lead.setRemark(leadLogs.getRemark());
//
//        leadLogs.setLead(lead);
//
//        lead.getLeadLogs().add(leadLogs);
//
//        Lead saveLead =  leadRespository.save(lead);
//
//        leadLogRespository.save(leadLogs);
//
//        try {
//            quartzSchedulerService.scheduleFollowUpJob(
//                    lead.getId(),
//                    lead.getName(),
//                    lead.getCreatorId(),
//                    lead.getCreatorType().toString(),
//                    leadLogs.getNextFollowUpDateTime(),
//                    leadLogs.getNextFollowUpType(),
//                    leadLogs.getId(), // Now the ID is not null
//                    lead.getProject().getName()
//            );
//
//        } catch (SchedulerException e) {
//            throw new RuntimeException(e);
//        }
//
//        return lead;
//
//    }
//
//    public List<Lead> getAllLead() {
//        return leadRespository.findAll();
//    }
//
//    public Lead getLeadById(Long id) {
//        return leadRespository.findById(id).orElseThrow(()-> new EntityNotFoundException("lead Id is not found"+id));
//    }
//
//
//    public Lead updateLead(Long id, LeadResquestDto dto) {
//        Lead lead = leadRespository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));
//
//        Project project = projectRepository.findById(dto.getProjectId())
//                .orElseThrow(() -> new RuntimeException("Project not found with id: " + dto.getProjectId()));
//
//        // Update lead fields using MapStruct
//        leadMapper.updateLeadFromDto(dto, lead);
//        lead.setProject(project);
//
//        // Handle logs manually without using mapper
//        if (dto.getLeadLogs() != null && !dto.getLeadLogs().isEmpty()) {
//            List<LeadLog> logs = new ArrayList<>();
//
//            for (LeadLogResponseDto logDto : dto.getLeadLogs()) {
//                LeadLog log = new LeadLog();
//                log.setStatus(logDto.getStatus());
//                log.setRemark(logDto.getRemark());
//                log.setLogDate(logDto.getLogDate());
//                // Set any other fields if needed
//                log.setLead(lead);
//                logs.add(log);
//            }
//
//            lead.getLeadLogs().clear();
//            lead.getLeadLogs().addAll(logs);
//
//            LeadLog latestLog = logs.get(logs.size() - 1);
//            lead.setStatus(latestLog.getStatus());
//            lead.setRemark(latestLog.getRemark());
//
//            if (lead.getDate() == null) {
//                lead.setDate(latestLog.getLogDate());
//            }
//
//            leadLogRespository.saveAll(logs);
//        }
//
//        return leadRespository.save(lead);
//    }
//
//
//
//
//
//    public List<Lead> getLeadsByProjectId(Long projectId) {
//        return leadRespository.findByProjectId(projectId);
//    }
//
//    @Transactional
//    public boolean deleteLead(Long id) {
//        Optional<Lead> leadOpt = leadRespository.findById(id);
//        if (leadOpt.isPresent()) {
//            // Delete all logs associated with this lead
//            leadLogRespository. deleteByLeadId(id); // You must define this method
//
//            try{
//
//                quartzSchedulerService.deleteFollowUpJob(leadOpt.get().getId());
//                notificationService.deleteNotificationByLeadId(id);
//
//            }catch (SchedulerException exception){
//                throw new RuntimeException(exception);
//            }
//
//            // Delete the lead
//            leadRespository.delete(leadOpt.get());
//            return true;
//        }
//        return false;
//    }
//
//
//    public List<Lead> getLeadsByUserIdAndUserRole(Long userId,LeadCreatorType userRole,Long projectId){
//
//        Project project = projectRepository.findById(projectId)
//                .orElseThrow(()-> new ResourceNotFoundException("Project is not found with id : "+projectId));
//
//        List<Lead> leads = leadRespository.findAllByCreatorIdAndCreatorTypeAndProject(userId,userRole,project);
//        return leads;
//    }
//
//
//    public List<Lead> todayLeadsByUserIdAndUserRole(Long userId,LeadCreatorType userRole){
//        List<Lead> leads = leadRespository.findAllByCreatorIdAndCreatorTypeAndLeadLogs_LogDate(userId,userRole,LocalDate.now());
//        return leads;
//    }
//
//
//}
//
//
//
////@Service
////public class LeadService {
////    @Autowired
////    private LeadRespository leadRespository;
////
////    @Autowired
////    private LeadLogRespository leadLogRespository;
////
////    @Autowired
////    private ProjectRepository projectRepository;
////    @Autowired
////    private LeadMapper leadMapper;
////    public Lead createlead(LeadResquestDto dto) {
////        Project project = projectRepository.findById(dto.getProjectId())
////                .orElseThrow(() -> new RuntimeException("Project not found"));
////
////        Lead lead = new Lead();
////        lead.setName(dto.getName());
////        lead.setPhone(dto.getPhone());
////        lead.setCity(dto.getCity());
////        lead.setDate(dto.getDate());
////        lead.setArea(dto.getArea());
////        lead.setBudget(dto.getBudget());
////        lead.setExecutedName(dto.getExecutedName());
////        lead.setStatus(dto.getStatus());
////        lead.setLeadStatus(dto.getLeadStatus());
////        lead.setRemark(dto.getRemark());
////        lead.setSiteName(dto.getSiteName());
////        lead.setProject(project);
////
////        return leadRespository.save(lead);
////    }
////
////
////    public Lead addLogsToLead(Long id, List<LeadLog> leadLogs) {
////        Lead lead = leadRespository.findById(id)
////                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
////        // Set the lead for each LeadLog
////        for (LeadLog log : leadLogs) {
////            log.setLead(lead); // Ensure Lead is set in each log
////        }
////        // Add the logs to the lead
////        lead.getLeadLogs().addAll(leadLogs);
////        // Update the lead's status based on the latest LeadLog status
////        if (!leadLogs.isEmpty()) {
////            LeadLog latestLog = leadLogs.get(leadLogs.size() - 1); // Get the latest added log
////            lead.setStatus(latestLog.getLead().getStatus()); // Update the lead status
////            lead.setRemark(latestLog.getRemark());
////        }
////        // Save the lead and the logs
////        leadLogRespository.saveAll(leadLogs);
////        return lead; // Return the updated lead
////    }
////
////    public List<Lead> getAllLead() {
////        return leadRespository.findAll();
////    }
////
////    public Lead getLeadById(Long id) {
////       return leadRespository.findById(id).orElseThrow(()-> new EntityNotFoundException("lead Id is not found"+id));
////    }
////
////
////    public Lead updateLead(Long id, LeadResquestDto dto) {
////        Lead lead = leadRespository.findById(id)
////                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));
////
////        Project project = projectRepository.findById(dto.getProjectId())
////                .orElseThrow(() -> new RuntimeException("Project not found with id: " + dto.getProjectId()));
////
////        // Update lead fields using MapStruct
////        leadMapper.updateLeadFromDto(dto, lead);
////        lead.setProject(project);
////
////        // Handle logs manually without using mapper
////        if (dto.getLeadLogs() != null && !dto.getLeadLogs().isEmpty()) {
////            List<LeadLog> logs = new ArrayList<>();
////
////            for (LeadLogResponseDto logDto : dto.getLeadLogs()) {
////                LeadLog log = new LeadLog();
////                log.setStatus(logDto.getStatus());
////                log.setRemark(logDto.getRemark());
////                log.setLogDate(logDto.getLogDate());
////                // Set any other fields if needed
////                log.setLead(lead);
////                logs.add(log);
////            }
////
////            lead.getLeadLogs().clear();
////            lead.getLeadLogs().addAll(logs);
////
////            LeadLog latestLog = logs.get(logs.size() - 1);
////            lead.setStatus(latestLog.getStatus());
////            lead.setRemark(latestLog.getRemark());
////
////            if (lead.getDate() == null) {
////                lead.setDate(latestLog.getLogDate());
////            }
////
////            leadLogRespository.saveAll(logs);
////        }
////
////        return leadRespository.save(lead);
////    }
////
////
////
////
////    public List<Lead> getLeadsByProjectId(Long projectId) {
////        return leadRespository.findByProjectId(projectId);
////    }
////    public boolean deleteLead(Long id) {
////        Optional<Lead> leadOpt = leadRespository.findById(id);
////        if (leadOpt.isPresent()) {
////            // Delete all logs associated with this lead
////            leadLogRespository. deleteByLeadId(id); // You must define this method
////
////            // Delete the lead
////            leadRespository.delete(leadOpt.get());
////            return true;
////        }
////        return false;
////    }
////
////
////
////}




package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.AddLeadLogRequest;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.LeadResquestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.UpdateLeadLogRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.RequestDto.UpdateLeadRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadLogResponse;
import com.nagpurproperty.NagpurProperty.DTO.LeadDto.ResponseDto.LeadResponse;
import com.nagpurproperty.NagpurProperty.Entity.Lead;
import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.LeadLogMapper;
import com.nagpurproperty.NagpurProperty.Mapper.LeadMapper;
import com.nagpurproperty.NagpurProperty.Repository.LeadLogRespository;
import com.nagpurproperty.NagpurProperty.Repository.LeadRespository;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import com.nagpurproperty.NagpurProperty.quartz.LeadQuartzSchedulerService;
import jakarta.persistence.EntityNotFoundException;
import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class LeadService {
    @Autowired
    private LeadRespository leadRespository;

    @Autowired
    private LeadLogRespository leadLogRespository;
    @Autowired
    private LeadQuartzSchedulerService leadQuartzSchedulerService;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private LeadMapper leadMapper;

    @Autowired
    private LeadLogMapper leadLogMapper;

    @Autowired
    private NotificationService notificationService;

    public Lead createlead(LeadResquestDto dto, Long currentUserId,String currentUserRole) {
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        Lead lead = new Lead();
        lead.setName(dto.getName());
        lead.setPhone(dto.getPhone());
        lead.setCity(dto.getCity());
        lead.setDate(dto.getDate());
        lead.setArea(dto.getArea());
        lead.setBudget(dto.getBudget());
        lead.setExecutedName(dto.getExecutedName());
        lead.setStatus(dto.getStatus());
        lead.setLeadStatus(dto.getLeadStatus());
        lead.setRemark(dto.getRemark());
        lead.setSiteName(dto.getSiteName());
        lead.setProject(project);
        lead.setSocialMediaName(dto.getSocialMediaName());
        lead.setLeadPriority(dto.getLeadPriority());


        LeadCreatorType leadCreatorType = LeadCreatorType.valueOf(currentUserRole);

        lead.setCreatorId(currentUserId);
        lead.setCreatorType(leadCreatorType);

        return leadRespository.save(lead);
    }


//    @Transactional
//    public Lead addLogsToLead(Long id, LeadLog leadLogs) {
//        Lead lead = leadRespository.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
//        lead.setStatus(leadLogs.getStatus());
//        lead.setRemark(leadLogs.getRemark());
//
//        leadLogs.setLead(lead);
//
//        lead.getLeadLogs().add(leadLogs);
//
//        Lead saveLead =  leadRespository.save(lead);
//
//        leadLogRespository.save(leadLogs);
//
//        try {
//            leadQuartzSchedulerService.scheduleFollowUpJob(
//                    lead.getId(),
//                    lead.getName(),
//                    lead.getCreatorId(),
//                    lead.getCreatorType().toString(),
//                    leadLogs.getNextFollowUpDateTime(),
//                    leadLogs.getNextFollowUpType(),
//                    leadLogs.getId(), // Now the ID is not null
//                    lead.getProject().getName()
//            );
//
//        } catch (SchedulerException e) {
//            throw new RuntimeException(e);
//        }
//
//        return lead;
//
//    }


    @Transactional
    public Lead addLogsToLead(Long id, AddLeadLogRequest leadLogRequest) {
        Lead lead = leadRespository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with ID: " + id));
        lead.setStatus(leadLogRequest.getStatus());
        lead.setRemark(leadLogRequest.getRemark());

        LeadLog leadLogs = leadLogMapper.convertRequestToEntity(leadLogRequest);
        leadLogs.setLead(lead);
        leadLogs.setNextFollowUpType(leadLogRequest.getFollowUpType());

        LocalDateTime nextFollowUpDateTime = leadLogRequest.getNextFollowUpDate().atTime(leadLogRequest.getNextFollowUpTime());

        ZoneId zone = ZoneId.of("Asia/Kolkata");

        ZonedDateTime zoneNextFollowUpDateTime = nextFollowUpDateTime.atZone(zone);

        leadLogs.setNextFollowUpDateTime(zoneNextFollowUpDateTime);

        lead.getLeadLogs().add(leadLogs);

        Lead saveLead =  leadRespository.save(lead);

        leadLogRespository.save(leadLogs);

        try {
            leadQuartzSchedulerService.scheduleFollowUpJob(
                    lead.getId(),
                    lead.getName(),
                    lead.getCreatorId(),
                    lead.getCreatorType().toString(),
                    leadLogs.getNextFollowUpDateTime(),
                    leadLogs.getNextFollowUpType(),
                    leadLogs.getId(), // Now the ID is not null
                    lead.getProject().getName()
            );

        } catch (SchedulerException e) {
            throw new RuntimeException(e);
        }

        return lead;

    }



    public List<Lead> getAllLead() {
        return leadRespository.findAll();
    }

    public LeadResponse getLeadById(Long id) {
        Lead lead = leadRespository.findById(id).orElseThrow(()-> new EntityNotFoundException("lead Id is not found"+id));

        List<LeadLogResponse> leadLogResponses = lead.getLeadLogs()
                .stream()
                .map(leadLog -> {
                    LeadLogResponse leadLogResponse = leadLogMapper.convertEntityToResponse(leadLog);
                    leadLogResponse.setNextFollowUpDate(leadLog.getNextFollowUpDateTime().toLocalDate());
                    leadLogResponse.setNextFollowUpTime(leadLog.getNextFollowUpDateTime().toLocalTime());
                    return leadLogResponse;
                }).toList();

        LeadResponse leadResponse = leadMapper.convertEntityToResponse(lead);
        leadResponse.setLeadLogResponses(leadLogResponses);
        return leadResponse;

    }


    public Lead updateLead(Long id, UpdateLeadRequestDto dto) {
        Lead lead = leadRespository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lead not found with id: " + id));

        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + dto.getProjectId()));

        leadMapper.updateLeadFromDto(dto,lead);

        if (dto.getLeadLogs() != null && !dto.getLeadLogs().isEmpty()) {
            List<LeadLog> existingLogs = lead.getLeadLogs();

            for (UpdateLeadLogRequestDto logDto : dto.getLeadLogs()) {
                if (logDto.getId() != null) {
                    // Try to update existing log
                    Optional<LeadLog> optionalLog = existingLogs.stream()
                            .filter(l -> l.getId().equals(logDto.getId()))
                            .findFirst();

                    if (optionalLog.isPresent()) {

                        ZoneId istZone = ZoneId.of("Asia/Kolkata");

                        LocalDateTime nextFollowUpLocal = logDto.getNextFollowUpDate()
                                .atTime(logDto.getNextFollowUpTime());

                        ZonedDateTime nextFollowUpZoned = nextFollowUpLocal.atZone(istZone);

                        LeadLog existingLog = optionalLog.get();
                        existingLog.setLogDate(logDto.getLogDate());
                        existingLog.setStatus(logDto.getStatus());
                        existingLog.setRemark(logDto.getRemark());
                        existingLog.setNextFollowUpDateTime(nextFollowUpZoned);
                        existingLog.setNextFollowUpType(logDto.getFollowUpType());

                        try {
                            leadQuartzSchedulerService.updateFollowUpJob(lead.getId(), lead.getName(), lead.getCreatorId(), lead.getCreatorType().toString(),
                                    existingLog.getNextFollowUpDateTime(), existingLog.getNextFollowUpType(), existingLog.getId(),lead.getProject().getName());
                        }
                        catch (SchedulerException e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        throw new RuntimeException("LeadLog not found with id: " + logDto.getId());
                    }

                }
            }

            // Set latest log status and remark
            LeadLog latestLog = lead.getLeadLogs().get(lead.getLeadLogs().size() - 1);
            lead.setStatus(latestLog.getStatus());
            lead.setRemark(latestLog.getRemark());
        }

        return leadRespository.save(lead);

    }





    public List<Lead> getLeadsByProjectId(Long projectId) {
        return leadRespository.findByProjectId(projectId);
    }

    @Transactional
    public boolean deleteLead(Long id) {
        Optional<Lead> leadOpt = leadRespository.findById(id);
        if (leadOpt.isPresent()) {
            // Delete all logs associated with this lead
            leadLogRespository. deleteByLeadId(id); // You must define this method

            try{

                leadQuartzSchedulerService.deleteFollowUpJob(leadOpt.get().getId());
                notificationService.deleteNotificationByLeadId(id);

            }catch (SchedulerException exception){
                throw new RuntimeException(exception);
            }

            // Delete the lead
            leadRespository.delete(leadOpt.get());
            return true;
        }
        return false;
    }


    public List<LeadResponse> getLeadsByUserIdAndUserRole(Long userId, LeadCreatorType userRole, Long projectId){

        Project project = projectRepository.findById(projectId)
                .orElseThrow(()-> new ResourceNotFoundException("Project is not found with id : "+projectId));

        List<Lead> leads = leadRespository.findAllByCreatorIdAndCreatorTypeAndProject(userId,userRole,project);

        List<LeadResponse> leadResponses = leads.stream()
                .map(lead -> {
                    List<LeadLogResponse> leadLogResponses = lead.getLeadLogs()
                            .stream()
                            .map(leadLog -> {
                                LeadLogResponse leadLogResponse = leadLogMapper.convertEntityToResponse(leadLog);
                                leadLogResponse.setNextFollowUpDate(leadLog.getNextFollowUpDateTime().toLocalDate());
                                leadLogResponse.setNextFollowUpTime(leadLog.getNextFollowUpDateTime().toLocalTime());
                                return leadLogResponse;
                            }).toList();
                   LeadResponse leadResponse =  leadMapper.convertEntityToResponse(lead);
                   leadResponse.setLeadLogResponses(leadLogResponses);
                   return leadResponse;
                }).toList();

        return leadResponses;
    }


    public List<Lead> todayLeadsByUserIdAndUserRole(Long userId,LeadCreatorType userRole){
        List<Lead> leads = leadRespository.findAllByCreatorIdAndCreatorTypeAndLeadLogs_LogDate(userId,userRole,LocalDate.now());
        return leads;
    }


}

