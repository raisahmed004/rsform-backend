package com.example.demo.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

@Service
public class OtpService {

//    @Value("${twilio.account.sid}")
//    private String accountSid;
//
//    @Value("${twilio.auth.token}")
//    private String authToken;
//
//    @Value("${twilio.phone.number}")
//    private String twilioPhoneNumber;

    private final JavaMailSender mailSender;

    // Stores OTP and expiry time (10 minutes)
    private final Map<String, String> otpStore = new HashMap<>();
    private final Map<String, Long> otpExpiryStore = new HashMap<>();

    public OtpService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Generate 6-digit OTP
    public String generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000);
        return String.valueOf(otp);
    }

    // Save OTP with 10-minute expiry
    public void saveOtp(String key, String otp) {
        otpStore.put(key, otp);
        otpExpiryStore.put(key, System.currentTimeMillis() + (10 * 60 * 1000)); // 10 minutes
    }

    // Verify OTP
    public boolean verifyOtp(String key, String enteredOtp) {
        if (!otpStore.containsKey(key)) return false;

        long expiry = otpExpiryStore.get(key);
        if (System.currentTimeMillis() > expiry) {
            otpStore.remove(key);
            otpExpiryStore.remove(key);
            return false; // expired
        }

        boolean valid = otpStore.get(key).equals(enteredOtp);

        if (valid) { // Remove OTP after successful verification
            otpStore.remove(key);
            otpExpiryStore.remove(key);
        }

        return valid;
    }

    // Send email OTP
    public void sendEmailOtp(String email, String otp) {
        saveOtp(email, otp);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otp + " (expires in 10 minutes)");
        mailSender.send(message);
    }

    // Send phone OTP via Twilio
//    public void sendPhoneOtp(String phone) {
//        String otp = generateOtp();
//        saveOtp(phone, otp);
//
//        Twilio.init(accountSid, authToken);
//
//        Message.creator(
//                new PhoneNumber(phone),
//                new PhoneNumber(twilioPhoneNumber),
//                "Your OTP is: " + otp + " (expires in 10 minutes)"
//        ).create();
//    }

    // Validate phone number format
    private static final String PHONE_REGEX = "^\\+?[1-9]\\d{1,14}$";
    public boolean isValidPhoneNumber(String phone) {
        return phone != null && Pattern.matches(PHONE_REGEX, phone);
    }
}
