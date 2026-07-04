package Login.Authentication.System.controller;




import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class DashboardController {

    @GetMapping("/api/dashboard")
    public Map<String, Object> dashboard(Authentication authentication) {

        Map<String, Object> response = new HashMap<>();

        response.put("message",
                "You have logged in successfully. Thank you for login.");

        response.put("loggedInUser", authentication.getName());

        return response;
    }
}