package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request.HolidayRequest;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.HolidayResponse;
import com.nagpurproperty.NagpurProperty.Entity.Holiday;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface HolidayMapper {

    Holiday convertHolidayRequestIntoHoliday(HolidayRequest holidayRequest);

    HolidayResponse convertHolidayIntoHolidayResponse(Holiday holiday);
}