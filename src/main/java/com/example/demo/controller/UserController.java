



//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import com.example.demo.service.OtpService;
//import com.example.demo.service.UserService;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.logging.Logger;
//
//@RestController
//@CrossOrigin(origins = {"http://localhost:4200", "http://myprofile.local:8080"})
//@RequestMapping("/api/users")
//public class UserController {
//
//    @Autowired
//    private OtpService otpService;
//    
//    @Autowired
//    private UserService userService;
//
//    private final Map<String, String> emailOtpMap = new HashMap<>();
//    // Storing OTPs in-memory
//    private final Map<String, String> phoneOtpMap = new HashMap<>();
//
//    // Endpoint to send OTP to email
//    @PostMapping("/send-email")
//    public ResponseEntity<Map<String, Object>> sendEmailOtp(@RequestBody Map<String, String> request) {
//    	
//    	String email = request.get("email");
//        String otp = otpService.generateOtp();
//        otpService.sendEmailOtp(email, otp);
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("success", true);
//        response.put("message", "OTP sent to email!");
//
//        return ResponseEntity.ok(response);
//    }
//
//    // Endpoint to verify email OTP
//    @PostMapping("/verify-email")
//    public ResponseEntity<Map<String, Object>> verifyEmailOtp(@RequestBody Map<String, String> request) {
//       
//    	String email = request.get("email");
//        String otp = request.get("otp");
//
//        boolean verified;
//		try {
//			verified = UserService.verifyEmailOtp(email, otp);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//       
//		//log.debug("Email: {} OTP: {} Verified: {}", email, otp, verified); // log the OTP verification process
//
//        Map<String, Object> response = new HashMap<>();
//        response.put("verified", "verified");
//
//        return ResponseEntity.ok(response);
//    }
//
//  //   Endpoint to send OTP to phone
//    @PostMapping("/send-phone")
//    public ResponseEntity<?> sendPhoneOtp(@RequestBody Map<String, String> body) {
//       
//    	String phone = body.get("phone");
//
//        if (phone == null || !phone.matches("^\\+\\d{10,15}$")) {
//            return ResponseEntity.badRequest().body(Map.of("error", "Please enter a valid phone number in E.164 format."));
//        }
//
//        try {
//            userService.sendPhoneOtp(phone);  // Call the service method to send OTP
//            return ResponseEntity.ok(Map.of("message", "OTP sent successfully!"));  // Return a JSON object with a message
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("error", "Failed to send OTP: " + e.getMessage()));
//        }
//    }
//
//    @PostMapping("/verify-phone")
//    public ResponseEntity<?> verifyPhone(@RequestBody Map<String, String> body) {
//      
//    	String phone = body.get("phone");
//        String otp = body.get("otp");
//
//        System.out.println("Received phone: " + phone + " and OTP: " + otp);
//
//        if (phone == null || otp == null) {
//            return ResponseEntity.badRequest()
//                .body(Map.of("error", "Phone and OTP are required"));
//        }
//
//        try {
//            boolean verified = userService.verifyPhoneOtp(phone, otp);
//
//            if (verified) {
//                return ResponseEntity.ok(Map.of("verified", true));
//            } else {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                        .body(Map.of("verified", false, "message", "Invalid OTP!")); // always JSON
//            }
//        } catch (Exception e) {
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("error", "Failed to verify OTP: " + e.getMessage())); // always JSON
//        }
//    }
//
//    // Endpoint to handle user registration (with email and phone OTP verification)
//    @PostMapping("/signup")
//    public String signup(@RequestBody Map<String, String> user) {
//        // Check if both email and phone are verified before allowing registration
//        String email = user.get("email");
//        String phone = user.get("phone");
//
//        if (!emailOtpMap.containsKey(email) && !phoneOtpMap.containsKey(phone)) {
//            return "Please verify both email and phone.";
//        }
//
//        // Proceed with user registration logic (e.g., saving the user to the database)
//        return "User successfully registered!";
//    }
//}
package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.OtpService;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:4200", "http://myprofile.local:8080"})
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private OtpService otpService;

    // ------------------- EMAIL OTP SEND -------------------
    @PostMapping("/send-email")
    public ResponseEntity<?> sendEmailOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        log.info("Sending email OTP to {}", email);

        String otp = otpService.generateOtp();
        otpService.saveOtp(email, otp);
        otpService.sendEmailOtp(email, otp);

        return ResponseEntity.ok(Map.of("success", true, "message", "OTP sent to email"));
    }

    // ------------------- EMAIL OTP VERIFY -------------------
    @PostMapping("/verify-email")
    public ResponseEntity<?> verifyEmailOtp(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String otp = request.get("otp");

        log.info("Verifying email OTP for {}", email);

        boolean verified = otpService.verifyOtp(email, otp);

        return ResponseEntity.ok(Map.of("verified", verified));
    }

    // ------------------- PHONE OTP SEND -------------------
//    @PostMapping("/send-phone")
//    public ResponseEntity<?> sendPhoneOtp(@RequestBody Map<String, String> body) {
//
//        String phone = body.get("phone");
//        log.info("Sending phone OTP to {}", phone);
//
//        String otp = otpService.generateOtp();
//        otpService.saveOtp(phone, otp);
//
//        try {
//            otpService.sendPhoneOtp(phone);
//            return ResponseEntity.ok(Map.of("message", "OTP sent to phone!"));
//        } catch (Exception e) {
//            log.error("Phone OTP error: {}", e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(Map.of("error", "Failed to send phone OTP"));
//        }
//    }
  
    // ------------------- PHONE OTP VERIFY -------------------
//    @PostMapping("/verify-phone")
//    public ResponseEntity<?> verifyPhone(@RequestBody Map<String, String> body) {
//
//        String phone = body.get("phone");
//        String otp = body.get("otp");
//
//        log.info("Verifying phone OTP for {}", phone);
//
//        boolean verified = otpService.verifyOtp(phone, otp);
//
//        return ResponseEntity.ok(Map.of("verified", verified));
//    }
}
