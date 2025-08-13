package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.Entity.Stationery;
import com.nagpurproperty.NagpurProperty.Repository.StationeryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StationeryService {

    @Autowired
    private StationeryRepository stationeryRepository;

    public Stationery createStationery(Stationery stationery) {
        return stationeryRepository.save(stationery);
    }

    public List<Stationery> getAllStationery() {
        return stationeryRepository.findAll();
    }

    public Stationery getStationeryById(Long id) {
        return stationeryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stationery not found with ID: " + id));
    }

    public Stationery updateStationery(Long id, Stationery stationery) {
        Stationery existing = getStationeryById(id);
        existing.setAmount(stationery.getAmount());
        existing.setRemark(stationery.getRemark());
        return stationeryRepository.save(existing);
    }

    public void deleteStationery(Long id) {
        stationeryRepository.deleteById(id);
    }
}
