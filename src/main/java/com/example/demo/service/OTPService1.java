//package com.example.demo.service;
//
//import java.util.HashMap;
//import java.util.Map;
//
//import org.springframework.stereotype.Service;
//
//@Service
//public class OTPService1 {
//
//	private final Map<String, String> otpStore = new HashMap<>();
//
//    public String generateOTP(String mobile) {
//        String otp = String.valueOf((int)(Math.random() * 900000) + 100000);
//        otpStore.put(mobile, otp);
//        return otp;
//    }
//
//    public boolean validateOTP(String mobile, String otp) {
//        return otp.equals(otpStore.get(mobile));
//    }
//}