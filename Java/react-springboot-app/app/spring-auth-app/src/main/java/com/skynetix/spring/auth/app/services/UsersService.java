package com.skynetix.spring.auth.app.services;
import com.skynetix.spring.auth.app.dto.LoginRequestBody;
import com.skynetix.spring.auth.app.dto.PasswordResetRequestBody;
import com.skynetix.spring.auth.app.entities.User;
import com.skynetix.spring.auth.app.repositories.UserRepository;
import com.skynetix.spring.auth.app.utils.ApiUtils;
import com.skynetix.spring.auth.app.utils.JwtUtils;
import com.skynetix.spring.auth.app.utils.ResponseBody;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    final UserRepository userRepository;
    final EmailService emailService;

    @Value("${spring.frontend.url}")
    private String frontendUrl;

    public UsersService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public Object registerUser(User body) {
        body.setVerified(false); // tempory set to true , will be changed later
        if (userRepository.findByEmail(body.getEmail()).isPresent()) {
            ResponseBody responseBody = new ResponseBody(400, false, "Email already exists", null);
            return ApiUtils.apiResponse(responseBody);
        }
        // step 2 , hash the password
        String hashedPassword = passwordEncoder.encode(body.getPassword());
        body.setPassword(hashedPassword);
        // step 3 , save the user to database
        User savedUser = userRepository.save(body);
        String jwtTokenOfEmail = JwtUtils.createJwtToken(savedUser.getEmail());
        String verificationLink = frontendUrl + "/verify-email?token=" + jwtTokenOfEmail;
        String emailContent = "Click the link to verify your email " + verificationLink;
        // step 4 , sending the verification email to user (will be implemented later)
        emailService.sendEmail(savedUser.getEmail(), "Verify your email", emailContent);
        ResponseBody responseBody = new ResponseBody(201, true, "User registered successfully", savedUser);
        return ApiUtils.apiResponse(responseBody);
    }

    public Object loginUser(LoginRequestBody body) {
        // step 1 , check if the user exists , if not return error
        User existingUser = userRepository.findByEmail(body.getEmail()).orElse(null);
        if (existingUser == null) {
            return ApiUtils.apiResponse(new ResponseBody(401, false, "Invalid email", null));
        }
        // step 2 , check if the password matches , if not return error
        boolean passwordsMatched = passwordEncoder.matches(body.getPassword(), existingUser.getPassword());
        if (!passwordsMatched) {
            return ApiUtils.apiResponse(new ResponseBody(401, false, "Invalid password", null));
        }
        // step 3 , check if email is verified , if not return error
        if (!existingUser.isVerified()) {
            return ApiUtils.apiResponse(new ResponseBody(401, false, "Email not verified", null));
        }
        // step 4 , generate JWT token and return it to user (will be implemented later)
        String jwtToken = JwtUtils.createJwtToken(existingUser.getEmail());
        // step 5 , return success response
        existingUser.setPassword("*****");
        return ApiUtils.apiResponse(
                new ResponseBody(201, true, "User logged in successfully", jwtToken));
    }

    public Object getLoggedInUser() {
        String email = (String) SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ApiUtils.apiResponse(new ResponseBody(403, false, "User not found", null));
        }
        user.setPassword("*****");
        return ApiUtils.apiResponse(new ResponseBody(200, true, "User fetched successfully", user));
    }

    public Object verifyEmail(String token) {
        String email = JwtUtils.validateJwtToken(token);
        if (email == null || email.isEmpty()) {
            return ApiUtils.apiResponse(new ResponseBody(400, false, "Invalid token", null));
        }
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ApiUtils.apiResponse(new ResponseBody(400, false, "Invalid token", null));
        }
        user.setVerified(true);
        userRepository.save(user);
        return ApiUtils.apiResponse(new ResponseBody(200, true, "Email verified successfully", null));
    }

    public Object sendPasswordResetEmail(String email){
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ApiUtils.apiResponse(new ResponseBody(400, false, "Email not found", null));
        }
        String jwtTokenOfEmail = JwtUtils.createJwtToken(email);
        String passwordResetLink = frontendUrl + "/reset-password?token=" + jwtTokenOfEmail;
        String emailContent = "Click the link to reset your password " + passwordResetLink;
        emailService.sendEmail(email, "Reset your password", emailContent);
        return ApiUtils.apiResponse(new ResponseBody(200, true, "Password reset email sent successfully", null));
    }

    public Object passwordReset(PasswordResetRequestBody body){
        String email = JwtUtils.validateJwtToken(body.getToken());
        if (email == null || email.isEmpty()) {
            return ApiUtils.apiResponse(new ResponseBody(400, false, "Invalid token", null));
        }
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return ApiUtils.apiResponse(new ResponseBody(400, false, "Invalid token", null));
        }
        String hashedPassword = passwordEncoder.encode(body.getPassword());
        user.setPassword(hashedPassword);
        userRepository.save(user);
        return ApiUtils.apiResponse(new ResponseBody(200, true, "Password reset successfully", null));
    }
}








