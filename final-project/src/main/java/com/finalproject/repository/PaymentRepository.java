package com.finalproject.repository;

import com.finalproject.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;


@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

    Long countByPaymentStatus(PaymentEntity.PaymentStatus status);

    @Query("SELECT SUM(p.amount) FROM PaymentEntity p WHERE p.paymentStatus = :status")
    BigDecimal sumAmountByPaymentStatus(PaymentEntity.PaymentStatus status);
}