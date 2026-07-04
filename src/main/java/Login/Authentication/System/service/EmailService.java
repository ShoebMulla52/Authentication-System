package Login.Authentication.System.service;

public interface EmailService {

    void sendResetPasswordEmail(String to, String resetLink);
}
