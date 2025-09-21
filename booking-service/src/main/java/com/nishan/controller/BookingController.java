package com.nishan.controller;

import com.nishan.domain.BookingStatus;
import com.nishan.dto.*;
import com.nishan.mapper.BookingMapper;
import com.nishan.model.Booking;
import com.nishan.model.SalonReport;
import com.nishan.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping("/{id}/book")
    public ResponseEntity<Booking> createBooking(
            @RequestParam("id") Long salonId,
            @RequestBody BookingRequestDTO bookingRequest
    ) throws Exception {
        UserDTO user = new UserDTO();
        user.setId(1L);

        SalonDTO salon = new SalonDTO();
        salon.setId(salonId);
        salon.setOpenTime(LocalTime.now());
        salon.setCloseTime(salon.getOpenTime().plusHours(12));

        Set<ServiceDTO> serviceDTOSet = new HashSet<>();
        ServiceDTO serviceDTO = new ServiceDTO();
        serviceDTO.setId(1L);
        serviceDTO.setPrice(399);
        serviceDTO.setDuration(45);
        serviceDTO.setName("HairCut");
        serviceDTO.setDescription("Hair Cut for Men");

        serviceDTOSet.add(serviceDTO);

        Booking booking = bookingService.createBooking(bookingRequest, user, salon, serviceDTOSet);
        return ResponseEntity.ok(booking);
    }

    private Set<BookingDTO> getBookingDTOs(List<Booking> bookings) {
        return bookings
                .stream()
                .map(booking -> {
                    return BookingMapper.toDTO(booking);
                })
                .collect(Collectors.toSet());
    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDTO>> getBookingsByCustomer() {
        List<Booking> bookings = bookingService.getBookingsByCustomerId(1L);
        return ResponseEntity.ok(getBookingDTOs(bookings));
    }

    @GetMapping("/salon")
    public ResponseEntity<Set<BookingDTO>> getBookingsBySalon() {
        List<Booking> bookings = bookingService.getBookingsBySalonId(1L);
        return ResponseEntity.ok(getBookingDTOs(bookings));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDTO> getBookingsById(
            @PathVariable("id") Long bookingId
    ) throws Exception {
        Booking booking = bookingService.getBookingsById(bookingId);
        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<BookingDTO> updateBookingStatus(
            @PathVariable("id") Long bookingId,
            @RequestParam BookingStatus status
    ) throws Exception {
        Booking booking = bookingService.updateBooking(bookingId, status);
        return ResponseEntity.ok(BookingMapper.toDTO(booking));
    }

    @GetMapping("/slots/salon/{id}/date/{date}")
    public ResponseEntity<List<BookingSlotDTO>> getBookedSlot(
            @PathVariable("id") Long salonId,
            @PathVariable(required = false) LocalDate date
    ) throws Exception {
        List<Booking> bookings = bookingService.getBookingsByDate(date, salonId);
        List<BookingSlotDTO> slotDTOs = bookings
                .stream()
                .map(booking -> {
                    BookingSlotDTO slotDTO = new BookingSlotDTO();
                    slotDTO.setStartTime(booking.getStartTime());
                    slotDTO.setEndTime(booking.getEndTime());
                    return slotDTO;
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(slotDTOs);
    }

    @GetMapping("/report")
    public ResponseEntity<SalonReport> getSalonReport() {
        SalonReport report = bookingService.getSalonReport(1L);
        return ResponseEntity.ok(report);
    }
}
