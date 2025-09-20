package com.Khatabook.Service;

import com.Khatabook.Dao.OtpTokenRepository;
import com.Khatabook.Model.OtpToken;
import com.Khatabook.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class OtpService {
    @Autowired
    private OtpTokenRepository otpTokenRepo;


    public OtpService(OtpTokenRepository otpTokenRepo){
        this.otpTokenRepo = otpTokenRepo;
    }

    public String generateOtp(User user){
        String otp = String.valueOf(10000 + new Random().nextInt(900000));

        OtpToken token = new OtpToken();
        token.setUser(user);
        token.setOtpCode(otp);
        token.setExpiryTime(LocalDateTime.now().plusMinutes(10));
        token.setUsed(false);

        return otp;
    }

    public Boolean verifyOtp(User user, String enteredOtp){
    Optional<OtpToken> token = otpTokenRepo.findValidOtp(user.getId(), enteredOtp,LocalDateTime.now());

    if (token.isPresent()){
        OtpToken valid = token.get();
        valid.setUsed(true);
        otpTokenRepo.save(valid);
        return true;
    }
    return false;
    }
}
