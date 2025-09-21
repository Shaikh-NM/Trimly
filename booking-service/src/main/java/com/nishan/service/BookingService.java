package com.nishan.service;

import com.nishan.domain.BookingStatus;
import com.nishan.dto.BookingRequestDTO;
import com.nishan.dto.SalonDTO;
import com.nishan.dto.ServiceDTO;
import com.nishan.dto.UserDTO;
import com.nishan.model.Booking;
import com.nishan.model.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {
    Booking createBooking(BookingRequestDTO booking, UserDTO user, SalonDTO salon,
                          Set<ServiceDTO> serviceDTOSet) throws Exception;

    List<Booking> getBookingsByCustomerId(Long customerId);

    List<Booking> getBookingsBySalonId(Long salonId);

    Booking getBookingsById(Long bookingId) throws Exception;

    Booking updateBooking(Long bookingId, BookingStatus status) throws Exception;

    List<Booking> getBookingsByDate(LocalDate date, Long salonId);

    SalonReport getSalonReport(Long salonId);
}
