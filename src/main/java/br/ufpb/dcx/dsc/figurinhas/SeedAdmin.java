package br.ufpb.dcx.dsc.figurinhas;

import br.ufpb.dcx.dsc.figurinhas.models.User;
import br.ufpb.dcx.dsc.figurinhas.services.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SeedAdmin implements CommandLineRunner {
    private final UserService userService;

    public SeedAdmin(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void run(String... args) {
        // Use findByUsernameId with admin's ID, or create a new method in UserService to find by username
        // Example using ID (assuming admin's ID is 1L)
        if (userService.findByUsername(1L) == null) {
            User admin = new User();
            admin.setUserId("admin");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            userService.createUser(admin); // senha será criptografada
        }
    }
}