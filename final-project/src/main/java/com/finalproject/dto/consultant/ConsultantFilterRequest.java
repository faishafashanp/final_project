package com.finalproject.dto.consultant;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantFilterRequest {

    private Long serviceId;
    private String experienceLevel;
    private BigDecimal minHourlyRate;
    private BigDecimal maxHourlyRate;

}
