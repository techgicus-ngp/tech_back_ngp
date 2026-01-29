package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AddMachineDto;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.MachineDTO;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;

import com.nagpurproperty.NagpurProperty.Mapper.AddMachineMapper;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AddMachineService {

    @Autowired
    private AddMachineRepository repository;

    @Autowired
    private AddMachineMapper mapper;

    public AddMachineDto create(AddMachineDto dto) {
        AddMachine machine = mapper.toEntity(dto);
        return mapper.toDto(repository.save(machine));
    }

    public List<AddMachineDto> getAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public AddMachineDto getById(Long id) {
        AddMachine machine = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine not found with id: " + id));
        return mapper.toDto(machine);
    }

    public AddMachineDto update(Long id, AddMachineDto dto) {
        AddMachine machine = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine not found with id: " + id));

        machine.setMachineName(dto.getMachineName());
        machine.setMechinetype(dto.getMechinetype());
        machine.setManufacturer(dto.getManufacturer());
        machine.setModel(dto.getModel());
        machine.setManufactureringYear(dto.getManufactureringYear());
        machine.setSerialNumber(dto.getSerialNumber());
        machine.setPurchaseDate(dto.getPurchaseDate());
        machine.setCurrentLocation(dto.getCurrentLocation());
        machine.setOperatorName(dto.getOperatorName());
        machine.setFuleCapacity(dto.getFuleCapacity());
        machine.setUsageType(dto.getUsageType());
        machine.setKmPerLiter(dto.getKmPerLiter());
        machine.setLiterPerHour(dto.getLiterPerHour());
        machine.setCurrentFuel(dto.getCurrentFuel());
        machine.setDescription(dto.getDescription());

        return mapper.toDto(repository.save(machine));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<MachineDTO> getAllMachines() {
        return repository.findAll()
                .stream()
                .map(machine -> new MachineDTO(machine.getId(), machine.getMachineName()))
                .collect(Collectors.toList());
    }
}
