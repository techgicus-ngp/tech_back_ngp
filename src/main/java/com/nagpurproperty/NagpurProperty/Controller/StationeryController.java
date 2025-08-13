package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.Entity.Stationery;
import com.nagpurproperty.NagpurProperty.Service.StationeryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stationery")
public class StationeryController {

    @Autowired
    private StationeryService stationeryService;

    @PostMapping("/create")
    public ResponseEntity<Stationery> createStationery(@RequestBody Stationery stationery) {
        return ResponseEntity.ok(stationeryService.createStationery(stationery));
    }

    @GetMapping
    public ResponseEntity<List<Stationery>> getAll() {
        return ResponseEntity.ok(stationeryService.getAllStationery());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stationery> getById(@PathVariable Long id) {
        return ResponseEntity.ok(stationeryService.getStationeryById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Stationery> update(@PathVariable Long id, @RequestBody Stationery stationery) {
        return ResponseEntity.ok(stationeryService.updateStationery(id, stationery));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        stationeryService.deleteStationery(id);
        return ResponseEntity.ok("Stationery deleted successfully");
    }
}
