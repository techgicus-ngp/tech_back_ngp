package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.HolidayRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.HolidayResponse;
import com.nagpurproperty.NagpurProperty.Entity.Holiday;
import com.nagpurproperty.NagpurProperty.Service.HolidayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@PreAuthorize("hasAnyRole('Admin','Head')")
public class HolidayController {

       private HolidayService holidayService;

    @Autowired
    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }



    @PostMapping("/add-holiday")
    public ResponseEntity<HolidayResponse> addHoliday(@RequestBody HolidayRequest holidayRequest){
        return ResponseEntity.ok(holidayService.addHoliday(holidayRequest));
    }


    @PutMapping("/update/holiday/{holidayId}")
    public ResponseEntity<HolidayResponse> updateHoliday(@PathVariable Long holidayId,@RequestBody HolidayRequest holidayRequest){
        return ResponseEntity.ok(holidayService.updateHoliday(holidayId,holidayRequest));
    }


    @DeleteMapping("/delete/holiday/{holidayId}")
    public ResponseEntity<?> deleteHoliday(@PathVariable Long holidayId){
        return ResponseEntity.ok(holidayService.deleteHoliday(holidayId));
    }


    @GetMapping("/get/holiday/{holidayId}")
    public ResponseEntity<HolidayResponse> getHolidayById(@PathVariable Long holidayId){
        return ResponseEntity.ok(holidayService.getHolidayById(holidayId));
    }


    //add month like 2025-01
    @GetMapping("/holiday/month/{yearMonth}")
    public ResponseEntity<List<HolidayResponse>> getHolidaysByMonth(@PathVariable String yearMonth){
        return ResponseEntity.ok(holidayService.getHolidaysByMonth(yearMonth));
    }


    @GetMapping("/holiday/year/{year}")
    public ResponseEntity<List<HolidayResponse>> getHolidaysByYear(@PathVariable int year){
        return ResponseEntity.ok(holidayService.getHolidayByYear(year));
    }
    @GetMapping("/All/holiday")
    public ResponseEntity<List<Holiday>> getAllHolidays(){
        return ResponseEntity.ok(holidayService.getAllHolidays());
    }
}