package nje.hu.pizza.configs;

import nje.hu.pizza.entities.Role;
import nje.hu.pizza.entities.User;
import nje.hu.pizza.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        userRepository.findByUsername("admin").ifPresent(userRepository::delete);


        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@pizza.hu");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);

        userRepository.save(admin);
        System.out.println("Admin létrehozva!");
        System.out.println("Username: admin");
        System.out.println("Password: admin123");
    }
}