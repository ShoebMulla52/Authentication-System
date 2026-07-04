package Login.Authentication.System.service;

import Login.Authentication.System.dto.*;


public interface UserService {

    SignupResponse register(SignupRequest request);

    LoginResponse login(LoginRequest request);

    String forgotPassword(ForgotPasswordRequest request);

    String resetPassword(ResetPasswordRequest request);

}