// CustomUserDetailsService.java

package nje.hu.pizza.services;

import nje.hu.pizza.entities.User; // ← A SAJÁT User osztályod!
import nje.hu.pizza.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Betöltjük a saját User osztályunkat
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Konvertáljuk Spring Security UserDetails-é
        return org.springframework.security.core.userdetails.User  // ← Itt kell a teljes név!
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name()) // "USER" vagy "ADMIN"
                .build();
    }
}