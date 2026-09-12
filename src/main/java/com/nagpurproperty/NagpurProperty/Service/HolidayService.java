package com.nagpurproperty.NagpurProperty.Service;


import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.HolidayRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.HolidayResponse;
import com.nagpurproperty.NagpurProperty.Entity.Holiday;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Mapper.HolidayMapper;
import com.nagpurproperty.NagpurProperty.Repository.HolidayRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class HolidayService {

          private HolidayRepository holidayRepository;

          private HolidayMapper holidayMapper;

    @Autowired
    public HolidayService(HolidayRepository holidayRepository, HolidayMapper holidayMapper) {
        this.holidayRepository = holidayRepository;
        this.holidayMapper = holidayMapper;
    }

    public HolidayResponse addHoliday(HolidayRequest holidayRequest){
        Holiday holiday = holidayMapper.convertHolidayRequestIntoHoliday(holidayRequest);

        Holiday saveHoliday = holidayRepository.save(holiday);

        HolidayResponse holidayResponse = holidayMapper.convertHolidayIntoHolidayResponse(saveHoliday);

        return holidayResponse;
    }

    public HolidayResponse updateHoliday(Long holidayId,HolidayRequest holidayRequest){
        Holiday holiday = holidayRepository.findById(holidayId)
                .orElseThrow(()-> new ResourceNotFoundException("Holiday with id : "+holidayId+" is not found"));

        holiday.setDate(holidayRequest.getDate());
        holiday.setDescription(holidayRequest.getDescription());

        Holiday saveHoliday = holidayRepository.save(holiday);

        HolidayResponse holidayResponse = holidayMapper.convertHolidayIntoHolidayResponse(saveHoliday);

        return holidayResponse;
    }

    public String deleteHoliday(Long holidayId){
        Holiday holiday = holidayRepository.findById(holidayId)
                .orElseThrow(()-> new ResourceNotFoundException("Holiday with id : "+holidayId+" is not found"));

        holidayRepository.delete(holiday);

        return "Holiday deleted succefully";
    }

    public HolidayResponse getHolidayById(Long holidayId){
        Holiday holiday = holidayRepository.findById(holidayId)
                .orElseThrow(()-> new ResourceNotFoundException("Holiday with id : "+holidayId+" is not found"));

        return holidayMapper.convertHolidayIntoHolidayResponse(holiday);
    }

    public List<HolidayResponse> getHolidaysByMonth(String yearMonth){
        YearMonth ym = YearMonth.parse(yearMonth); //Format : YYYY-MM
        LocalDate start = ym.atDay(1); // 1 st day of month
        LocalDate end = ym.atEndOfMonth();

        List<Holiday> monthlyHolidays = holidayRepository.findByDateBetween(start,end);

        List<HolidayResponse> holidayResponses = monthlyHolidays.stream()
                .map(holiday -> {
                    HolidayResponse holidayResponse = holidayMapper.convertHolidayIntoHolidayResponse(holiday);
                    return holidayResponse;
                }).toList();

        return holidayResponses;
    }


    public List<HolidayResponse> getHolidayByYear(int year){
        LocalDate start = LocalDate.of(year,1,1);
        LocalDate end = LocalDate.of(year,12,31);

        List<Holiday> holidays = holidayRepository.findByDateBetween(start,end);

        List<HolidayResponse> holidayResponses = holidays.stream()
                .map(holiday -> {
                    HolidayResponse holidayResponse = holidayMapper.convertHolidayIntoHolidayResponse(holiday);
                    return holidayResponse;
                }).toList();

        return holidayResponses;

    }


    public List<Holiday> getAllHolidays() {
        return holidayRepository.findAll();
    }
}