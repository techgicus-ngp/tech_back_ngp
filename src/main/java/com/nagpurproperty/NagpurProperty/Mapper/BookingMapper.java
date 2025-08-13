package com.nagpurproperty.NagpurProperty.Mapper;

import com.nagpurproperty.NagpurProperty.DTO.BookingDto.BookingRequestDto;
import com.nagpurproperty.NagpurProperty.Entity.Booking;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")

public interface BookingMapper {

    Booking toEntity(BookingRequestDto Dto);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void updateBookingFromDto(BookingRequestDto dto, @MappingTarget Booking booking);
}
