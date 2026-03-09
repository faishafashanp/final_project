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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;
    private final AvailabilitySlotRepository slotRepository;
    private final UserRepository userRepository;

    @Override
    public BookingResponse createBooking(CreateBookingRequest request, Long customerId) {

        AvailabilitySlotEntity slot = slotRepository.findById(request.getSlotId())
                .orElseThrow(() -> new RuntimeException("Slot not found"));

        if (slot.getIsBooked()) {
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

        return BookingMapper.toResponse(booking);
    }
}
