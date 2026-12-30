package com.skynetix.spring.auth.app.controllers;
import com.skynetix.spring.auth.app.dto.LoginRequestBody;
import com.skynetix.spring.auth.app.dto.PasswordResetRequestBody;
import com.skynetix.spring.auth.app.entities.User;
import com.skynetix.spring.auth.app.services.UsersService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/users")
@CrossOrigin(origins = "http://localhost:5173") // this is temporary till we add the spring security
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


    @PostMapping("/reset-password")
    public Object resetPassword(@RequestBody PasswordResetRequestBody body) {
        return usersService.passwordReset(body);
    }
}
