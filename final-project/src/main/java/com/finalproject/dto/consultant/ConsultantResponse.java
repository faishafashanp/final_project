package com.finalproject.dto.consultant;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConsultantResponse {

    private Long consultantId;
    private String name;
    private String experienceLevel;
    private BigDecimal hourlyRate;
    private Boolean isActive;

}
