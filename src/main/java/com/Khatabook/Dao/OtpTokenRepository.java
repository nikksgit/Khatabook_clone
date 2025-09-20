package com.Khatabook.Dao;

import com.Khatabook.Model.OtpToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OtpTokenRepository extends JpaRepository<OtpToken, Long> {
    @Query("SELECT o FROM OtpToken o WHERE o.user.id = :userId AND o.otpCode = :otp AND o.isUsed = false AND o.expiryTime > :now")
    Optional<OtpToken> findValidOtp(Long userId, String otp, LocalDateTime now);
}