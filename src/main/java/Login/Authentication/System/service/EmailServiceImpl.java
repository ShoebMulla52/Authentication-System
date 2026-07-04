package Login.Authentication.System.service;



import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {



    private final JavaMailSender mailSender;

    @Override
    public void sendResetPasswordEmail(String to, String resetLink) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);

        message.setSubject("Reset Your Password");

        message.setText(
                "Click the link below to reset your password:\n\n"
                        + resetLink);

        mailSender.send(message);
    }
}