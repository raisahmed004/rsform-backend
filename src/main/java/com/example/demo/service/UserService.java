//package com.example.demo.service;
//
//
//import com.example.demo.entity.User;
//import com.example.demo.repository.UserRepository;
//import com.twilio.Twilio;
//import com.twilio.rest.api.v2010.account.Message;
//import com.twilio.type.PhoneNumber;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//import java.util.Random;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Service
//public class UserService {
//
//    @Autowired
//    private static UserRepository userRepository;
//
//    @Autowired
//    private OtpService otpService;
//    
//    @Value("${twilio.account.sid}")
//    private String accountSid;
//
//    @Value("${twilio.auth.token}")
//    private String authToken;
//
//    @Value("${twilio.phone.Number}")
//    private String twilioPhoneNumber;
//
//    private final Map<String, String> otpStorage = new HashMap<>();
//    
//
//    public User registerUser(User user) {
//        // Generate OTPs
//        String emailOtp = otpService.generateOtp();
//        
//        String phoneOtp = otpService.generateOtp();
//
//        user.setEmailOtp(emailOtp);
//        user.setPhoneOtp(phoneOtp);
//
//        // Save user in DB
//        userRepository.save(user);
//
//        // Send OTPs
//        otpService.sendEmailOtp(user.getEmail(), emailOtp);
//      //  otpService.sendPhoneOtp(user.getPhone(), phoneOtp);
//
//        return user;
//    }
//
//    public static boolean verifyEmailOtp(String email, String otp) {
//        Optional<User> optionalUser = userRepository.findByEmail(email);
//        if (optionalUser.isPresent()) {
//            User user = optionalUser.get();
//            return otp.equals(user.getEmailOtp());
//        }
//        return false;
//    }
//
//    public void sendPhoneOtp(String phone) {
//        
//    	String otp = generateOtp(); // Generate OTP
//        otpStorage.put(phone, otp); // Store OTP for that phone number
//        System.out.println("Stored OTP: " + otp); // Log OTP for debugging
//
//        // Twilio setup and sending message (Twilio logic here...)
//        Twilio.init(accountSid, authToken);
//        Message.creator(
//                new PhoneNumber(phone),
//                new PhoneNumber(twilioPhoneNumber),
//                "Your OTP is: " + otp
//        ).create();
//    }
//    
//    public boolean verifyPhoneOtp(String phone, String otp) {
//        
//    	String storedOtp = otpStorage.get(phone); // Get stored OTP
//        System.out.println("Received OTP: " + otp); // Log received OTP
//        System.out.println("Stored OTP: " + storedOtp); // Log stored OTP
//
//        if (storedOtp == null) {
//            System.out.println("No OTP found for this phone."); // If no OTP is found
//            return false;
//        }
//
//        boolean isValid = storedOtp.equals(otp); // Compare the stored OTP with received OTP
//        System.out.println("OTP is valid: " + isValid); // Log result
//
//        if (isValid) {
//            otpStorage.remove(phone); // Remove OTP after successful verification
//        }
//
//        return isValid; // Return the verification result
//    }
//
//    // Generate a random 6-digit OTP
//    private String generateOtp() {
//        int otp = 100000 + new Random().nextInt(900000); // Generate 6-digit OTP
//        return String.valueOf(otp);
//    }
//
//}
