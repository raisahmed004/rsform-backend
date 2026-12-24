//package com.example.demo.controller;
//
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.example.demo.entity.User1;
//import com.example.demo.repository.UserRepository1;
//import com.example.demo.service.GoogleTokenVerifierService;
//import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
//
//@RestController
//@RequestMapping("/api/auth")
//@CrossOrigin(origins = "http://localhost:4200")
//public class GmailAuthController {
//
//    @Autowired
//    private GoogleTokenVerifierService googleVerifier;
//
//    @Autowired
//    private UserRepository1 userRepo;
//
//    @PostMapping("/google")
//    public ResponseEntity<?> loginWithGoogle(@RequestBody Map<String, String> request) throws Exception {
//    	
//        String idToken = request.get("idToken");
//
//        GoogleIdToken.Payload payload = googleVerifier.verifyToken(idToken);
//
//        if (payload == null) {
//            return ResponseEntity.status(401).body("Invalid Google token");
//        }
//
//        String email = payload.getEmail();
//        String name = (String) payload.get("name");
//
//        // Check if user exists, else register automatically
//        User1 user = userRepo.findByEmail(email).orElseThrow();
//
//        // Optional: Generate JWT token for your app
//        return ResponseEntity.ok(Map.of(
//                "message", "Login successful",
//                "email", email,
//                "name", name
//        ));
//    }
//}
