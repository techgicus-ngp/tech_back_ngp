package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Booking;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    List<Booking> findByLayoutId(Long layoutId);

    List<Booking> findByLayoutIdAndBookingStatus(Long layoutId, BookingStatus bookingStatus);

}
