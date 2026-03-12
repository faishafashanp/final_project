package com.finalproject.service.booking;

import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.dto.booking.CreateBookingRequest;
import com.finalproject.entity.AvailabilitySlotEntity;
import com.finalproject.entity.BookingEntity;
import com.finalproject.entity.UserEntity;
import com.finalproject.mapper.BookingMapper;
import com.finalproject.repository.AvailabilitySlotRepository;
import com.finalproject.repository.BookingRepository;
import com.finalproject.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;
    private final AvailabilitySlotRepository slotRepository;
    private final UserRepository userRepository;

    @Transactional
    @Override
    public BookingResponse createBooking(CreateBookingRequest request, Long customerId) {

        log.info("Customer {} attempting to book slot {}", customerId, request.getSlotId());

        AvailabilitySlotEntity slot = slotRepository.findById(request.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.getIsBooked()) {

            log.warn("Booking failed: Slot {} already booked", request.getSlotId());

            throw new RuntimeException("Slot already booked");
        }

        UserEntity customer = userRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BookingEntity booking = BookingEntity.builder()
                .customer(customer)
                .consultant(slot.getConsultant())
                .service(slot.getService())
                .slot(slot)
                .status(BookingEntity.BookingStatus.PENDING)
                .bookingTime(LocalDateTime.now())
                .notes(request.getNotes())
                .build();

        slot.setIsBooked(true);

        bookingRepository.save(booking);

        log.info("Booking successfully created for customer {} on slot {}", customerId, request.getSlotId());

        return BookingMapper.toResponse(booking);
    }

    @Override
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toResponse)
                .toList();
    }
}
