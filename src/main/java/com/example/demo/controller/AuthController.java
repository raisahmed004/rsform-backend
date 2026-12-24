package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.ProfileDTO;
import com.example.demo.dto.RefreshTokenRequest;
import com.example.demo.dto.UserRequest;
import com.example.demo.dto.UserResponse;
import com.example.demo.entity.DeveloperType;
import com.example.demo.entity.Profile;
import com.example.demo.entity.Qualification;
import com.example.demo.entity.Role;
import com.example.demo.entity.Technologies;
import com.example.demo.entity.User;
import com.example.demo.repository.ProfileRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.CustomUserDetailsService;
import com.example.demo.service.DeveloperTypeService;
import com.example.demo.service.ProfileService;
import com.example.demo.service.QualificationService;
import com.example.demo.service.TechnologiesService;
import com.example.demo.util.JwtUtil;

import io.jsonwebtoken.JwtException;

@RestController
@CrossOrigin(origins = {"http://localhost:4200", "http://myprofile.local:8080"})
@RequestMapping("/api/auth")
public class AuthController {
	
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;
    
    @Value("${upload.path}")
    private String uploadPath;
    
    @Autowired
    private CustomUserDetailsService userDetailsService;

    
//    @PostMapping("/signup")
//    public ResponseEntity<?> registerUser(@RequestBody User user) {
//    	
//        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
//        	
//            return ResponseEntity.badRequest().body("Username is already taken");
//        }
//        
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        
//    //   user.addRole(Role.ROLE_USER);
//        
//        Role defaultRole = roleRepository.findByName("ROLE_USER")
//                .orElseThrow(() -> new RuntimeException("Default role not found"));
//
//			user.getRoles().add(defaultRole);
//			userRepository.save(user);
//
//        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
//    }
    
    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            logger.warn("Attempt to register with existing username: {}", user.getUsername());
            return ResponseEntity.badRequest().body("Username is already taken");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role defaultRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role not found"));
        user.getRoles().add(defaultRole);
        userRepository.save(user);

        logger.info("User registered successfully with username: {}", user.getUsername());
        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }

    
    @PostMapping("/signup1")
    public ResponseEntity<?> registerUser1(@RequestBody User user) {
    	
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
        	
            return ResponseEntity.badRequest().body("Username is already taken");
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
    //   user.addRole(Role.ROLE_USER);
        
        Role defaultRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Default role not found"));

			user.getRoles().add(defaultRole);
			userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "User registered successfully"));
    }
    
    
    
    
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody UserRequest request) {
//        try {
//            authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
//            );
//        } catch (BadCredentialsException e) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect username or password");
//        }
//
//        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
//        final String jwt = jwtUtil.generateToken(userDetails);
//
//        return ResponseEntity.ok(new UserResponse(jwt));
//    }
   
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody UserRequest request) {
//        try {
//            authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(
//                    request.getEmail(), 
//                    request.getPassword()
//                )
//            );
//        } catch (BadCredentialsException e) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                .body("Incorrect username or password");
//        }
//
//        // Load user
//        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
//
//        // Generate JWT
//        final String jwt = jwtUtil.generateToken(userDetails);
//
//        // Extract role
//        String role = userDetails.getAuthorities()
//                        .stream()
//                        .findFirst()
//                        .map(auth -> auth.getAuthority())
//                        .orElse("ROLE_USER");
//
//        // Return token + role
//        return ResponseEntity.ok(new UserResponse(jwt, role));
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
      authenticationManager.authenticate(
         new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
      
      logger.info("Login attempt for email: {}", req.getEmail());
      
      UserDetails userDetails = userDetailsService.loadUserByUsername(req.getEmail());
      String jwt = jwtUtil.generateToken(userDetails);
      String role = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .findFirst()
                    .orElseThrow();  // or handle empty
      logger.info("Login successful for email: {}", req.getEmail());
      return ResponseEntity.ok(new AuthResponse(jwt, role));
    }

    
    @Autowired
    private ProfileRepository profileRepository;

    
    @Autowired
    private ProfileService profileService;
    
    @PostMapping(value="/registration", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Profile> registerStudent(
            @RequestPart("data") ProfileDTO studentDTO,
            @RequestPart("file") MultipartFile file) throws IOException {

        try {
            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(uploadPath, filename);
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, file.getBytes());

            Profile savedStudent = profileService.saveStudent(studentDTO, file);

            logger.info("Profile registered successfully: {} with file {}", studentDTO.getName(), filename);
            return ResponseEntity.ok(savedStudent);

        } catch(Exception e) {
            logger.error("Error registering profile: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

//    @PostMapping(value="/registration", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    
//    public ResponseEntity<Profile> registerStudent(
//            @RequestPart("data") ProfileDTO studentDTO,
//            @RequestPart("file") MultipartFile file) throws IOException {
//        
//        try {
//            // 1. Generate a unique filename
//            String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
//
//            // 2. Save file to folder
//            Path filePath = Paths.get(uploadPath, filename);
//            Files.createDirectories(filePath.getParent());
//            Files.write(filePath, file.getBytes());
//
//            // 3. Save data
//            Profile savedStudent = profileService.saveStudent(studentDTO, file);
//            System.out.println("Data inserted...");
//
//            return ResponseEntity.ok(savedStudent);
//
//        } catch(Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
//   
   
    
    @Autowired
    private DeveloperTypeService developerTypeService;

    @GetMapping("/developertype")
    public List<DeveloperType> getDeveloperType() {
        return developerTypeService. getAllDeveloperType();
    }
    
    
    
    @Autowired
    private QualificationService qualificationService;

    @GetMapping("/qualification")
    public List<Qualification> getQualifications() {
        return qualificationService.getAllQualifications();
    }
    
    @Autowired
    private TechnologiesService technologiesService;

    @GetMapping("/technologies")
    public List<Technologies> getTechnologies() {
        return technologiesService.getAllTechnologies();
    } 
    

   // @Transactional(readOnly = true)
    @GetMapping("/users")
    public List<Profile> getAllUsers() {
        return profileRepository.findAll();
    }
    

//    @DeleteMapping("/users/{id}")
//    public ResponseEntity deleteUser(@PathVariable Long id) {
//    	profileService.deleteProfile(id);
//        return ResponseEntity.noContent().build();
//    }
    
    @DeleteMapping("/users/{id}")
    public ResponseEntity deleteUser(@PathVariable Long id) {
        try {
            profileService.deleteProfile(id);
            logger.info("Deleted user with ID: {}", id);
            return ResponseEntity.noContent().build();
        } catch(Exception e) {
            logger.error("Error deleting user with ID {}: {}", id, e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        Profile user = profileService.getUserById(id);
        if(user != null) {
            logger.info("Fetched user with ID: {}", id);
            return ResponseEntity.ok(user);
        } else {
            logger.warn("User not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    
    
//    @GetMapping("/users/{id}")
//    public ResponseEntity<?> getUserById(@PathVariable Long id) {
//    	Profile user  = profileService.getUserById(id);
//        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
//    }
//    
    
//    @PostMapping("/refresh")
//    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
//        String refreshToken = request.getRefreshToken();
//        try {
//            if (jwtUtil.isTokenExpired(refreshToken)) {
//                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Refresh token expired");
//            }
//
//            String username = jwtUtil.extractUsername(refreshToken);
//            // Optionally check token exists in DB or cache if stored
//            String newAccessToken = jwtUtil.generateToken(username, 1000 * 60 * 1); // 15 mins
//
//            return ResponseEntity.ok(new AuthResponse(newAccessToken, refreshToken));
//            
//        } catch (JwtException e) {
//        	
//        	
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid refresh token");
//            
//        }
//    
//  }
}

//login key with auth :AIzaSyC1mC2tVsvsGaFyb901cxsPO819sXl19FI

