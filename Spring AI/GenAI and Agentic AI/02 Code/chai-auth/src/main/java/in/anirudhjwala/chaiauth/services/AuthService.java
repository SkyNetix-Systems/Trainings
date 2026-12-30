package in.anirudhjwala.chaiauth.services;

import in.anirudhjwala.chaiauth.dtos.LoginDto;
import in.anirudhjwala.chaiauth.dtos.SignupDto;
import in.anirudhjwala.chaiauth.dtos.UserDto;
import in.anirudhjwala.chaiauth.entities.User;
import in.anirudhjwala.chaiauth.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserDto signUp(SignupDto signupDto) {
        Optional<User> user = userRepository.findByEmail(signupDto.getEmail());

        if (user.isPresent()) {
            throw new BadCredentialsException("User with email " + signupDto.getEmail() + " is already present");
        }

        User toBeCreated = modelMapper.map(signupDto, User.class);
        toBeCreated.setPassword(passwordEncoder.encode(toBeCreated.getPassword()));

        User savedUser = userRepository.save(toBeCreated);

        return modelMapper.map(savedUser, UserDto.class);
    }

    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getPassword()
                )
        );

        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);

        return token;
    }
}
