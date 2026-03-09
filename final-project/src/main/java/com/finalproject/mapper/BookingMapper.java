package com.finalproject.mapper;

import com.finalproject.dto.booking.BookingResponse;
import com.finalproject.entity.BookingEntity;

public class BookingMapper {

    public static BookingResponse toResponse(BookingEntity booking) {

        return BookingResponse.builder()
                .bookingId(booking.getId())
                .customerName(booking.getCustomer().getName())
                .consultantName(booking.getConsultant().getUser().getName())
                .serviceName(booking.getService().getName())
                .date(booking.getSlot().getDate())
                .startTime(booking.getSlot().getStartTime())
                .endTime(booking.getSlot().getEndTime())
                .status(booking.getStatus().name())
                .bookingTime(booking.getBookingTime())
                .build();
    }
}
