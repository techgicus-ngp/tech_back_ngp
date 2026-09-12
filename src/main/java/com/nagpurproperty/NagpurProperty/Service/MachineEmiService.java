package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto.MachineEmiRequestDTO;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.EMIDto.MachineEmiResponseDTO;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.MachineEmi;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.MachineEmiRepository;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineEmiService {

    @Autowired
    private MachineEmiRepository machineEmiRepository;

    @Autowired
    private AddMachineRepository machineRepository;

    public MachineEmi addMachineEmi(MachineEmiRequestDTO machineEmiRequestDTO, Long id) {
        AddMachine machine=machineRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Machine is not Found "+id));
        MachineEmi emi =new MachineEmi();
        emi.setEmiAmount(machineEmiRequestDTO.getEmiAmount());
        emi.setEmiDate(machineEmiRequestDTO.getEmiDate());
        emi.setEmiClosedDate(machineEmiRequestDTO.getEmiClosedDate());
        // THE MISSING PART
        emi.setMachine(machine);

        return machineEmiRepository.save(emi);

    }


    // ---------------- READ ALL ----------------
    public List<MachineEmiResponseDTO> getAllEmi() {
        return machineEmiRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // ---------------- READ BY ID ----------------
    public MachineEmiResponseDTO getEmiById(Long id) {
        MachineEmi emi = machineEmiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EMI not found: " + id));

        return convertToDTO(emi);
    }

    // ---------------- UPDATE ----------------
    public MachineEmiResponseDTO updateEmi(Long id, MachineEmiRequestDTO dto) {
        MachineEmi emi = machineEmiRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("EMI not found: " + id));

        emi.setEmiAmount(dto.getEmiAmount());
        emi.setEmiDate(dto.getEmiDate());
        emi.setEmiClosedDate(dto.getEmiClosedDate());

        MachineEmi updated = machineEmiRepository.save(emi);

        return convertToDTO(updated);
    }

    // ---------------- DELETE ----------------
    public void deleteEmi(Long id) {
        if (!machineEmiRepository.existsById(id)) {
            throw new RuntimeException("EMI not found: " + id);
        }
        machineEmiRepository.deleteById(id);
    }

    // ---------------- Convert Entity -> DTO ----------------
    public MachineEmiResponseDTO convertToDTO(MachineEmi emi) {
        MachineEmiResponseDTO dto = new MachineEmiResponseDTO();

        dto.setId(emi.getId());
        dto.setEmiAmount(emi.getEmiAmount());
        dto.setEmiDate(emi.getEmiDate());
        dto.setEmiClosedDate(emi.getEmiClosedDate());

        if (emi.getMachine() != null) {
            dto.setMachineId(emi.getMachine().getId());
            dto.setMachineName(emi.getMachine().getMachineName());
        }

        return dto;
    }

    public List<MachineEmiResponseDTO> getEmiByMachineId(Long machineId) {

        List<MachineEmi> emis = machineEmiRepository.findByMachineId(machineId);

        return emis.stream()
                .map(this::convertToDTO)
                .toList();
    }


}
