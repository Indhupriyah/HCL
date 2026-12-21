package daily.day29;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

    @GetMapping("/public")
    public String publicPage() {
        return "This page is available to everyone.";
    }

    @GetMapping("/student")
    public String studentPage() {
        return "Authenticated user access granted.";
    }

    @GetMapping("/admin")
    public String adminPage() {
        return "Welcome, Admin!";
    }
}
