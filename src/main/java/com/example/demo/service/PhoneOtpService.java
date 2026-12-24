//package com.example.demo.service;
//
//import java.util.Map;
//import java.util.Random;
//import java.util.concurrent.ConcurrentHashMap;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.stereotype.Service;
//import com.twilio.Twilio;
//import com.twilio.exception.ApiException;
//import com.twilio.rest.api.v2010.account.Message;
//import com.twilio.type.PhoneNumber;
//
//import com.twilio.Twilio;
//
//
//@Service
//public class PhoneOtpService {
//
//    private Map<String, String> otpStorage = new ConcurrentHashMap<>();
//
////    @Autowired
////    private RedisTemplate<String, String> redisTemplate;
////    
//    @Value("${twilio.account.sid}")
//    private String accountSid;
//
//    @Value("${twilio.auth.token}")
//    private String authToken;
//
//    @Value("${twilio.phone.Number}")
//    private String twilioPhoneNumber;
//    
//    // Generate and send OTP via Twilio
//    public void sendPhoneOtp(String phone) {
//        String otp = generateOtp(); // Generate OTP
//        otpStorage.put(phone, otp); // Store OTP for that phone number
//
//        System.out.println("Stored OTP: " + otp); // Log the OTP for debugging
//
//        Twilio.init(accountSid, authToken);
//
//        Message.creator(
//                new PhoneNumber(phone),
//                new PhoneNumber(twilioPhoneNumber),
//                "Your OTP is: " + otp
//        ).create();
//    }
//
//    // Verify OTP
//    public boolean verifyPhoneOtp(String phone, String otp) {
//        String storedOtp = redisTemplate.opsForValue().get(phone);  // Retrieve OTP from Redis
//
//        System.out.println("Received OTP: " + otp);
//        System.out.println("Stored OTP from Redis: " + storedOtp);
//
//        if (storedOtp == null) {
//            System.out.println("No OTP found for this phone.");
//            return false;
//        }
//
//        boolean isValid = storedOtp.equals(otp);
//        System.out.println("Is OTP valid: " + isValid);
//
//        if (isValid) {
//            redisTemplate.delete(phone);  // Remove OTP from Redis after successful verification
//        }
//
//        return isValid;
//    }
//    private String generateOtp() {
//        int otp = 100000 + new Random().nextInt(900000); // Generate 6-digit OTP
//        return String.valueOf(otp);
//    }
//    
//    
//}
