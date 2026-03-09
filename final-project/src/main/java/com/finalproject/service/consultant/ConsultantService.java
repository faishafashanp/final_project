package com.finalproject.service.consultant;

import com.finalproject.dto.consultant.ConsultantResponse;
import java.util.List;

public interface ConsultantService {

    List<ConsultantResponse> getConsultants(Long serviceId, String experienceLevel);

}
