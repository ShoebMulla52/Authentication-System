package Login.Authentication.System.service;

import Login.Authentication.System.service.UserService;
import Login.Authentication.System.dto.*;
import Login.Authentication.System.security.CustomUserDetails;
import Login.Authentication.System.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import Login.Authentication.System.entity.User;
import Login.Authentication.System.repository.UserRepository;

import Login.Authentication.System.security.CustomUserDetails;
import Login.Authentication.System.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final UserRepository repository;
    private final PasswordEncoder encoder;

    @Override
    public SignupResponse register(SignupRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Password and Confirm Password do not match.");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(encoder.encode(request.getPassword()))
                .role("ROLE_USER")
                .createdAt(LocalDateTime.now())
                .build();

        repository.save(user);

        return new SignupResponse("User Registered Successfully");
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(

                        new UsernamePasswordAuthenticationToken(

                                request.getEmail(),
                                request.getPassword()

                        )
                );

        CustomUserDetails user =
                (CustomUserDetails) authentication.getPrincipal();

        String token =
                jwtService.generateToken(user.getUsername());

        return new LoginResponse(

                "Login Successful",

                token
        );
    }

    // forgot password logic

    @Override
    public String forgotPassword(ForgotPasswordRequest request) {

        User user = repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String resetToken = UUID.randomUUID().toString();

        user.setResetToken(resetToken);

        repository.save(user);
        String resetLink =
                "http://localhost:3000/reset-password?token=" + resetToken;

        emailService.sendResetPasswordEmail(
                user.getEmail(),
                resetLink);

        return "Password reset link sent successfully.";


    }

    @Override
    public String resetPassword(ResetPasswordRequest request) {

        if (!request.getNewPassword()
                .equals(request.getConfirmPassword())) {

            throw new RuntimeException("Passwords do not match");
        }

        User user = repository.findByResetToken(request.getToken())
                .orElseThrow(() ->
                        new RuntimeException("Invalid reset token"));

        user.setPassword(
                passwordEncoder.encode(request.getNewPassword()));

        user.setResetToken(null);

        repository.save(user);

        return "Password reset successfully";
    }




}