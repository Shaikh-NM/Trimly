package com.nishan.service.implementation;

import com.nishan.domain.BookingStatus;
import com.nishan.dto.BookingRequestDTO;
import com.nishan.dto.SalonDTO;
import com.nishan.dto.ServiceDTO;
import com.nishan.dto.UserDTO;
import com.nishan.model.Booking;
import com.nishan.model.SalonReport;
import com.nishan.repository.BookingRepository;
import com.nishan.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImplementation implements BookingService {
    private final BookingRepository bookingRepository;

    public boolean isTimeSlotAvailable(SalonDTO salon,
                                       LocalDateTime bookingStartTime,
                                       LocalDateTime bookingEndTime) throws Exception {
        LocalDateTime salonOpenTime = salon.getOpenTime().atDate(bookingStartTime.toLocalDate());
        LocalDateTime salonCloseTime = salon.getCloseTime().atDate(bookingStartTime.toLocalDate());

        if (bookingStartTime.isBefore(salonOpenTime) || bookingEndTime.isAfter(salonCloseTime)) {
            throw new Exception("Booking time must be within salon's working hours");
        }

        List<Booking> existingBookings = getBookingsBySalonId(salon.getId());
        for (Booking existingBooking : existingBookings) {
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            if (bookingStartTime.isBefore(existingBookingEndTime) && bookingEndTime.isAfter(existingBookingEndTime)) {
                throw new Exception("slot not available, choose different time.");
            }
            if (bookingStartTime.isEqual(existingBookingStartTime) || bookingEndTime.isEqual(existingBookingEndTime)) {
                throw new Exception("slot not available, choose different time.");
            }
        }
        return true;
    }

    @Override
    public Booking createBooking(BookingRequestDTO booking,
                                 UserDTO user,
                                 SalonDTO salon,
                                 Set<ServiceDTO> serviceDTOSet) throws Exception {
        int totalDuration = serviceDTOSet.stream()
                .mapToInt(ServiceDTO::getDuration)
                .sum();

        LocalDateTime bookingStartTime = booking.getStartTime();
        LocalDateTime bookingEndTime = bookingStartTime.plusMinutes(totalDuration);

        Boolean isSlotAvailable = isTimeSlotAvailable(salon, bookingStartTime, bookingEndTime);
        int totalPrice = serviceDTOSet
                .stream()
                .mapToInt(ServiceDTO::getPrice)
                .sum();

        Set<Long> idList = serviceDTOSet
                .stream()
                .map(ServiceDTO::getId)
                .collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salon.getId());
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookingStatus.PENDING);
        newBooking.setStartTime(bookingStartTime);
        newBooking.setEndTime(bookingEndTime);
        newBooking.setTotalPrice(totalPrice);

        return bookingRepository.save(newBooking);
    }


    @Override
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsBySalonId(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingsById(Long bookingId) throws Exception {
        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new Exception("Booking Not Found");
        }
        return booking;
    }

    @Override
    public Booking updateBooking(Long bookingId, BookingStatus status) throws Exception {
        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking == null) {
            throw new Exception("Booking Not Found");
        }
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {
        return dateTime.toLocalDate().equals(date);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {
        List<Booking> allBookings = getBookingsBySalonId(salonId);
        if (date == null) {
            return allBookings;
        }

        return allBookings
                .stream()
                .filter(booking ->
                        isSameDate(booking.getStartTime(), date) || isSameDate(booking.getEndTime(), date)
                )
                .collect(Collectors.toList());

    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
        List<Booking> bookings = getBookingsBySalonId(salonId);
        Double totalEarnings = bookings
                .stream()
                .mapToDouble(Booking::getTotalPrice)
                .sum();

        int totalBookings = bookings.size();

        List<Booking> cancelledBookings = bookings
                .stream()
                .filter(booking -> booking.getStatus().equals(BookingStatus.CANCELLED))
                .collect(Collectors.toList());

        Double totalRefund = cancelledBookings
                .stream()
                .mapToDouble(Booking::getTotalPrice)
                .sum();

        SalonReport newSalonReport = new SalonReport();
        newSalonReport.setSalonId(salonId);
        newSalonReport.setCancelledBookings(cancelledBookings.size());
        newSalonReport.setTotalBookings(bookings.size());
        newSalonReport.setTotalEarnings(totalEarnings);
        newSalonReport.setTotalRefund(totalRefund);
        return newSalonReport;
    }
}
