package com.finalproject.dto;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReportSummary {
    private Long totalBookings;
    private Long completedPayments;
    private BigDecimal totalRevenue;
    private Long activeConsultants;
}
