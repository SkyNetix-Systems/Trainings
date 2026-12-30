package com.skynetix.spring.auth.app.controllers;
import com.skynetix.spring.auth.app.dto.LoginRequestBody;
import com.skynetix.spring.auth.app.dto.PasswordResetRequestBody;
import com.skynetix.spring.auth.app.entities.User;
import com.skynetix.spring.auth.app.services.UsersService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/users")
@CrossOrigin(origins = "http://localhost:3000") // this is temporary till we add the spring security
public class UsersController {
    final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping("/register")
    public Object registerUser(@RequestBody User body) {
        return usersService.registerUser(body);
    }

    @PostMapping("/login")
    public Object loginUser(@RequestBody LoginRequestBody body) {
        return usersService.loginUser(body);
    }

    @GetMapping("/get-logged-in-user")
    public Object getLoggedInUser() {
        return usersService.getLoggedInUser();
    }

    @PostMapping("/verify-email")
    public  Object verifyEmail(@RequestParam String token) {
        return usersService.verifyEmail(token);
    }

    @PostMapping("/send-password-reset-mail")
    public Object sendPasswordResetMail(@RequestParam String email) {
        return usersService.sendPasswordResetEmail(email);
    }

    @PostMapping("/reset-password")
    public Object resetPassword(@RequestBody PasswordResetRequestBody body) {
        return usersService.passwordReset(body);
    }
}
