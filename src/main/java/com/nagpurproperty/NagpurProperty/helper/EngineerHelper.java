package com.nagpurproperty.NagpurProperty.helper;

import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.EngineerLoginResponse;
import com.nagpurproperty.NagpurProperty.DTO.EngineerDto.RoleDto;
import com.nagpurproperty.NagpurProperty.DTO.MaterialDto.SimpleEngineerDto;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import org.hibernate.annotations.Comments;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EngineerHelper {
    public EngineerLoginResponse convertToEngineerLoginResponse(Engineer engineer) {
        EngineerLoginResponse dto = new EngineerLoginResponse();
        dto.setId(engineer.getId());
        dto.setName(engineer.getName());
        dto.setEmail(engineer.getEmail());
        dto.setPhoneNo(engineer.getPhoneNo());

        if (engineer.getAllowedSite() != null) {
            List<SimpleEngineerDto> projects = engineer.getAllowedSite().stream()
                    .map(site -> {
                        SimpleEngineerDto projDto = new SimpleEngineerDto();
                        projDto.setId(site.getId());
                        projDto.setName(site.getName());
//                        projDto.setStatus(site.getStatus().name());
//                        projDto.setLocation(site.getLocation());
                        return projDto;
                    })
                    .collect(Collectors.toList());
            dto.setAllowedSite(projects);
        }

        if (engineer.getRole() != null) {
            List<RoleDto> roles = engineer.getRole().stream()
                    .map(role -> {
                        RoleDto roleDto = new RoleDto();
                        roleDto.setRoleName(role.getRoleName());
                        roleDto.setRoleDescription(role.getRoleDescription());
                        return roleDto;
                    })
                    .collect(Collectors.toList());
            dto.setRole(roles);
        }

        return dto;
    }

}
