package com.finalproject.repository;

import com.finalproject.entity.AvailabilitySlotEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailabilitySlotRepository extends JpaRepository<AvailabilitySlotEntity, Long> {

    List<AvailabilitySlotEntity> findByConsultantId(Long consultantId);

}

