package com.finalproject.controller;

import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.dto.booking.CreateBookingRequest;
import com.finalproject.service.booking.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/{customerId}")
    public BookingResponse createBooking(
            @PathVariable Long customerId,
            @RequestBody CreateBookingRequest request) {

        return bookingService.createBooking(request, customerId);
    }
}
