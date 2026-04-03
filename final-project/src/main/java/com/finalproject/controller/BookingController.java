package com.finalproject.controller;

import com.finalproject.dto.WebResponse;
import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.dto.booking.CreateBookingRequest;
import com.finalproject.service.booking.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/{customerId}")
    @ResponseStatus(HttpStatus.CREATED)
    public WebResponse<BookingResponse> createBooking(
            @PathVariable Long customerId,
            @RequestBody CreateBookingRequest request) {

        BookingResponse response = bookingService.createBooking(request, customerId);

        return WebResponse.<BookingResponse>builder()
                .status("success")
                .message("Booking created successfully")
                .data(response)
                .build();
    }
}
