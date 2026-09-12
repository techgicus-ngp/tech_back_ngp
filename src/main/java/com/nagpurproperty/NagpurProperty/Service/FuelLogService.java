package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.MachineDto.AverageHistoryDTO;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.FuelLogResponseDto;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.Driver;
import com.nagpurproperty.NagpurProperty.Entity.FuelLog;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.DriverRepository;
import com.nagpurproperty.NagpurProperty.Repository.FuelLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class FuelLogService {
    private final FuelLogRepository fuelLogRepository;

    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private AddMachineRepository vehicleRepository;

    public FuelLogService(FuelLogRepository fuelLogRepository) {
        this.fuelLogRepository = fuelLogRepository;
    }

    public FuelLog addFuelLog(FuelLog log) {
        return fuelLogRepository.save(log);
    }

    public List<FuelLogResponseDto> getLogsByVehicle(Long vehicleId) {
        return fuelLogRepository.findByVehicleIdOrderByOdometerReadingAsc(vehicleId)
                .stream()
                .map(log -> {
                    String driverName = driverRepository.findById(log.getDriverId())
                            .map(Driver::getName)
                            .orElse("Unknown Driver");

                    String machineName = vehicleRepository.findById(log.getVehicleId())
                            .map(AddMachine::getMachineName)
                            .orElse("Unknown Vehicle");

                    String date = log.getFilledAt().toLocalDate().toString();
                    String time = log.getFilledAt().toLocalTime().toString();

                    return new FuelLogResponseDto(
                            log.getId(),
                            driverName,
                            machineName,
                            log.getOdometerReading(),
                            log.getFuelFilled(),
                            log.getPricePerLiter(),
                            log.getTotalPrice(),
                            date,
                            time
                    );
                })
                .toList();
    }


    // ✅ Calculate Average Mileage
    public Double calculateAverage(Long vehicleId) {
        List<FuelLog> logs = fuelLogRepository.findByVehicleIdOrderByOdometerReadingAsc(vehicleId);
        if (logs.size() < 2) return 0.0;

        double distance = logs.get(logs.size() - 1).getOdometerReading() - logs.get(0).getOdometerReading();
        double fuel = logs.stream().mapToDouble(FuelLog::getFuelFilled).sum();

        if (fuel == 0) return 0.0;
        return distance / fuel; // KM per Liter
    }

    public List<AverageHistoryDTO> getAverageHistory(Long vehicleId) {
        List<FuelLog> logs = fuelLogRepository.findByVehicleIdOrderByOdometerReadingAsc(vehicleId);
        List<AverageHistoryDTO> history = new ArrayList<>();

        for (int i = 1; i < logs.size(); i++) {
            FuelLog prev = logs.get(i - 1);
            FuelLog curr = logs.get(i);

            double distance = curr.getOdometerReading() - prev.getOdometerReading();
            double fuel = curr.getFuelFilled();
            double mileage = fuel == 0 ? 0.0 : distance / fuel;

            String date = curr.getFilledAt().toLocalDate().toString();
            String time = curr.getFilledAt().toLocalTime().toString();

            history.add(new AverageHistoryDTO(
                    date,
                    time,
                    distance,
                    fuel,
                    mileage
            ));
        }
        return history;
    }

}
