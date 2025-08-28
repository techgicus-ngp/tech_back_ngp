package com.nagpurproperty.NagpurProperty.DTO.MachineDto;

public class MachineDTO {
    private Long id;
    private String machineName;

    public MachineDTO(Long id, String machineName) {
        this.id = id;
        this.machineName = machineName;
    }

    public Long getId() {
        return id;
    }

    public String getMachineName() {
        return machineName;
    }
}
