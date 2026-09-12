package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.BookingDto.BookingRequestDto;
import com.nagpurproperty.NagpurProperty.DTO.BookingDto.BookingResponseDto;
import com.nagpurproperty.NagpurProperty.DTO.BookingDto.ProjectBookingSummary;
import com.nagpurproperty.NagpurProperty.DTO.BookingDto.ProjectViseBookingSummaryRespond;
import com.nagpurproperty.NagpurProperty.Entity.Booking;
import com.nagpurproperty.NagpurProperty.Entity.Layout;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.BookingStatus;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LayoutStatus;
import com.nagpurproperty.NagpurProperty.Mapper.BookingMapper;
import com.nagpurproperty.NagpurProperty.Repository.BookingRepository;
import com.nagpurproperty.NagpurProperty.Repository.LayoutRepository;
import com.nagpurproperty.NagpurProperty.Repository.ProjectRepository;
import jakarta.persistence.Access;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Bookingservice {
    @Autowired
    private BookingRepository bookingRepository;
    @Autowired
    private LayoutRepository layoutRepository;
    @Autowired
    private BookingMapper bookingMapper;

    @Autowired
    private ProjectRepository projectRepository;


    public Booking createBooking(BookingRequestDto dto) {
        Booking booking = bookingMapper.toEntity(dto);

        Layout layout = layoutRepository.findById(dto.getLayoutId())
                .orElseThrow(() -> new RuntimeException("Layout not found"));

        // Check status before booking (optional but safe)
        if (layout.getLayoutStatus() == LayoutStatus.BOOKED ) {
            throw new RuntimeException("Layout is already booked or sold");
        }

        // Change layout status
        layout.setLayoutStatus(LayoutStatus.BOOKED);

        // Attach layout to booking
        booking.setLayout(layout);

        // Save both (because layout is already managed, no need to explicitly call layoutRepository.save)
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }



    public List<Booking> getBookingsByLayoutId(Long layoutId) {
        return bookingRepository.findByLayoutId(layoutId);
    }


    public Booking updateBooking(Long id, BookingRequestDto dto) {
        Booking existing = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!existing.getLayout().getId().equals(dto.getLayoutId())) {
            Layout newLayout = layoutRepository.findById(dto.getLayoutId())
                    .orElseThrow(() -> new RuntimeException("New layout not found"));

            if (newLayout.getLayoutStatus() == LayoutStatus.BOOKED) {
                throw new RuntimeException("Selected layout is already booked");
            }

            existing.getLayout().setLayoutStatus(LayoutStatus.AVAILABLE);
            newLayout.setLayoutStatus(LayoutStatus.BOOKED);
            existing.setLayout(newLayout);
        }

        bookingMapper.updateBookingFromDto(dto, existing);

        return bookingRepository.save(existing);
    }
//    @Transactional
//    public void cancelBooking(Long bookingId) {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new RuntimeException("Booking not found"));
//
//        Layout layout = booking.getLayout();
//
//        // Remove the booking
//        bookingRepository.delete(booking);
//
//        // Change layout status back to AVAILABLE (or your default status)
//        layout.setLayoutStatus(LayoutStatus.AVAILABLE);
//    }


//    @Transactional
//    public Booking cancelBooking(Long bookingId) {
//        Booking booking = bookingRepository.findById(bookingId)
//                .orElseThrow(() -> new RuntimeException("Booking not found"));
//
//        // Set status to CANCELLED (not deleting)
//        booking.setBookingStatus(BookingStatus.CANCELLED);
//
//        Layout layout = booking.getLayout();
//        if (layout != null) {
//            layout.setLayoutStatus(LayoutStatus.AVAILABLE);
//            layoutRepository.save(layout);
//        }
//
//        return bookingRepository.save(booking);
//    }

    @Transactional
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking is already cancelled");
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);

        Layout layout = booking.getLayout();
        if (layout != null) {
            // Check if any other booking for the same layout is still BOOKED
            boolean hasOtherActiveBookings = layout.getBookings().stream()
                    .anyMatch(b -> b.getId() != bookingId && b.getBookingStatus() == BookingStatus.BOOKED);

            if (!hasOtherActiveBookings) {
                layout.setLayoutStatus(LayoutStatus.AVAILABLE);
                layoutRepository.save(layout);
            }
        }

        return bookingRepository.save(booking);
    }

    public List<Booking> getBookedBookingsByLayout(Long layoutId) {
        return bookingRepository.findByLayoutIdAndBookingStatus(layoutId, BookingStatus.BOOKED);
    }

    public List<Booking> getCencelledBookingsByLayout(Long layoutId) {
        return bookingRepository.findByLayoutIdAndBookingStatus(layoutId, BookingStatus.CANCELLED);
    }



        public ProjectBookingSummary getProjectBookingsByProjectId(Long projectId) {
            // Fetch project
            Project project = projectRepository.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));

            // Collect booked layouts
            List<Layout> bookedLayouts = project.getLayouts().stream()
                    .filter(l -> "BOOKED".equalsIgnoreCase(l.getLayoutStatus().toString()))
                    .toList();

            if (bookedLayouts.isEmpty()) {
                throw new RuntimeException("No booked layouts found for projectId: " + projectId);
            }

            // Map booked layouts to ProjectViseBookingSummaryRespond including booking details
            List<ProjectViseBookingSummaryRespond> bookingResponses = bookedLayouts.stream().map(layout -> {
                ProjectViseBookingSummaryRespond res = new ProjectViseBookingSummaryRespond();
                res.setId(layout.getId());
                res.setPlotno(layout.getPlotNo());
                res.setSize(layout.getSize());
                res.setBookingStatus(BookingStatus.BOOKED);

                // Map Booking details if present
                Booking booking = layout.getBookings().stream()
                        .filter(b -> b.getBookingStatus() == BookingStatus.BOOKED)
                        .findFirst()
                        .orElse(null);

                if (booking != null) {
                    res.setCustomerName(booking.getCustomerName());
                    res.setAddress(booking.getAddress());
                    res.setCity(booking.getCity());
                    res.setState(booking.getState());
                    res.setKhNo(booking.getKhNo());
                    res.setMouza(booking.getMouza());
                    res.setPhno(booking.getPhno());
                    res.setTotalAmount(booking.getTotalAmount());
                }

                return res;
            }).toList();

            ProjectBookingSummary summary = new ProjectBookingSummary();
            summary.setProjectId(project.getId());
            summary.setProjectName(project.getName());
            summary.setTotalBookedLayouts((long) bookedLayouts.size());
            summary.setBookings(bookingResponses);

            return summary;
        }
    }

