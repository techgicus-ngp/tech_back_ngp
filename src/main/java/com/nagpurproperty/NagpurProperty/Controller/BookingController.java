package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.BookingDto.BookingRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.BookingDto.BookingResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.BookingDto.ProjectBookingSummary;
import com.nagpurproperty.NagpurProperty.Entity.Booking;
import com.nagpurproperty.NagpurProperty.Service.Bookingservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private Bookingservice bookingservice;

    @PostMapping("/createBooking")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    ResponseEntity<Booking> createbooking(@RequestBody BookingRequestDto dto){
        Booking createBooking=bookingservice.createBooking(dto);
        return ResponseEntity.ok(createBooking);
    }
    @GetMapping("/booking")
    public List<Booking> getAllBookings() {
        return bookingservice.getAllBookings();
    }

    @GetMapping("/booking/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingservice.getBookingById(id);
    }
    @PutMapping("/updateBooking/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee')")
    public ResponseEntity<Booking> updateBooking(@PathVariable Long id, @RequestBody BookingRequestDto dto) {
        return ResponseEntity.ok(bookingservice.updateBooking(id, dto));
    }

    @GetMapping("/layout/{layoutId}")
    public List<Booking> getBookingsByLayout(@PathVariable Long layoutId) {
        return bookingservice.getBookingsByLayoutId(layoutId);
    }


//    @PutMapping("/cancelled-booking/{id}")
//    @PreAuthorize("hasRole('Admin')")
//    public ResponseEntity<Booking> cancelBooking(@PathVariable Long id) {
//        Booking cancelledBooking = bookingservice.cancelBooking(id);
//        return ResponseEntity.ok(cancelledBooking);
//    }


    @PutMapping("/cancelled-booking/{id}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        try {
            Booking cancelledBooking = bookingservice.cancelBooking(id);
            return ResponseEntity.ok(cancelledBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @GetMapping("/bookings/layout/{layoutId}/booked")
    public ResponseEntity<List<Booking>> getBookedBookings(@PathVariable Long layoutId) {
        List<Booking> bookedList = bookingservice.getBookedBookingsByLayout(layoutId);
        return ResponseEntity.ok(bookedList);
    }

    @GetMapping("/bookings/layout/{layoutId}/cencelled")
    public ResponseEntity<List<Booking>> getCencelledBookings(@PathVariable Long layoutId) {
        List<Booking> bookedList = bookingservice.getCencelledBookingsByLayout(layoutId);
        return ResponseEntity.ok(bookedList);
    }
    @GetMapping("/project-wise/{projectId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<ProjectBookingSummary> getProjectBookings(@PathVariable Long projectId) {
        ProjectBookingSummary summary = bookingservice.getProjectBookingsByProjectId(projectId);
        return ResponseEntity.ok(summary);
    }

}
