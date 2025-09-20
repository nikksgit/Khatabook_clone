package com.Khatabook.Controller;

import com.Khatabook.Dao.UserDao;
import com.Khatabook.Model.User;
import com.Khatabook.Service.OtpService;
import com.Khatabook.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("khatabook/Auth")
public class AuthController {
    @Autowired
    private UserDao userDao;

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    public AuthController(UserDao userDao, UserService userService, OtpService otpService){
        this.userDao = userDao;
        this.otpService = otpService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String userName, @RequestParam String password){
        boolean ok = userService.login(userName, password);
        return ok ? ResponseEntity.ok("Login Successfull")
                   : ResponseEntity.status(401).body("Invalid credentials");
    }

    @PostMapping("/forget-password")
    public ResponseEntity<String> forgetPassword(@RequestParam String mobileNumber){
        User user = userDao.findByMobileNumber(mobileNumber).
                orElseThrow(() -> new RuntimeException("Mobile not registered"));
        String otp = otpService.generateOtp(user);
        return ResponseEntity.ok("OTP sent to registered mobile (demo OTP:"+otp+")");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestParam String mobileNumber, @RequestParam String Otp){
        User user = userDao.findByMobileNumber(mobileNumber).
                orElseThrow(() -> new RuntimeException("Mobile not regietered"));
        boolean valid = otpService.verifyOtp(user,Otp);
        return valid ? ResponseEntity.ok("Otp verified ✅ processed to reset password")
                : ResponseEntity.badRequest().body("Invalid or Expired OTP");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword (@RequestParam String mobileNumber, @RequestParam String newPassword){
        User user = userDao.findByMobileNumber(mobileNumber).
                orElseThrow(() -> new RuntimeException("mobile not registered"));
        userService.resetPassword(user, newPassword);
        return ResponseEntity.ok("Password reset successfully ✅ Please login with new password ");
    }


}
