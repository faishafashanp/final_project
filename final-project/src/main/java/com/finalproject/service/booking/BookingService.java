package com.finalproject.service.booking;

import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.dto.booking.CreateBookingRequest;

import java.util.List;

public interface BookingService {

    BookingResponse createBooking(CreateBookingRequest request, Long customerId);

    List<BookingResponse> getAllBookings();
}
