package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.MachineDto.TripDto.TripRequest;
import com.nagpurproperty.NagpurProperty.DTO.MachineDto.TripDto.TripResponse;
import com.nagpurproperty.NagpurProperty.Entity.AddMachine;
import com.nagpurproperty.NagpurProperty.Entity.Driver;
import com.nagpurproperty.NagpurProperty.Entity.Trip;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.DriverStatus;
import com.nagpurproperty.NagpurProperty.Repository.AddMachineRepository;
import com.nagpurproperty.NagpurProperty.Repository.DriverRepository;
import com.nagpurproperty.NagpurProperty.Repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final AddMachineRepository machineRepository;
    private final DriverRepository driverRepository;

    public TripService(TripRepository tripRepository,
                       AddMachineRepository machineRepository,
                       DriverRepository driverRepository) {
        this.tripRepository = tripRepository;
        this.machineRepository = machineRepository;
        this.driverRepository = driverRepository;
    }

    public Trip createTrip(TripRequest request) {
        AddMachine machine = machineRepository.findById(request.getMachineId())
                .orElseThrow(() -> new RuntimeException("Machine not found"));

        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));
        if (driver.getDriverStatus() != DriverStatus.ACTIVE) {
            throw new RuntimeException("Driver is not active. Cannot assign trip.");
        }

        Trip trip = new Trip();
        trip.setSiteName(request.getSiteName());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setMachine(machine);
        trip.setDriver(driver);

        return tripRepository.save(trip);
    }

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

//    public List<TripResponse> getAllTrips() {
//        return tripRepository.findAll().stream()
//                .map(trip -> new TripResponse(
//                        trip.getId(),
//                        trip.getSiteName(),
//                        trip.getStartDate(),
//                        trip.getEndDate(),
//                        trip.getMachine().getMachineName(),   // assuming relation
//                        trip.getDriver().getName(),
//                        trip.getDriver().getEmail(),
//                        trip.getDriver().getDriverStatus().toString()
//                ))
//                .toList();
//    }

    public Trip getTripById(Long id) {
        return tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));
    }

    public Trip updateTrip(Long id, TripRequest request) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        AddMachine machine = machineRepository.findById(request.getMachineId())
                .orElseThrow(() -> new RuntimeException("Machine not found"));
        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        trip.setSiteName(request.getSiteName());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setMachine(machine);
        trip.setDriver(driver);

        return tripRepository.save(trip);
    }

    public void deleteTrip(Long id) {
        tripRepository.deleteById(id);
    }


}
