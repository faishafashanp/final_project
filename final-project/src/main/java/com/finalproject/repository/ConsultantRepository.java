package com.finalproject.repository;

import com.finalproject.entity.ConsultantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConsultantRepository extends JpaRepository<ConsultantEntity, Long> {

    List<ConsultantEntity> findByExperienceLevel(ConsultantEntity.ExperienceLevel experienceLevel);

    Long countByIsActive(Boolean isActive);
}
