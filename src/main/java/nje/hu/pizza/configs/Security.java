package nje.hu.pizza.configs;

import nje.hu.pizza.services.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class Security {

    private final CustomUserDetailsService userDetailsService;

    public Security(CustomUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Nyilvános oldalak (mindenki láthatja)
                        .requestMatchers("/", "/index", "/register",  "/pizzak", "/kategoriak", "/kapcsolat", "/css/**", "/js/**", "/images/**", "/webfonts/**").permitAll()
                        .requestMatchers("/pizzak", "/kategoriak", "/kapcsolat","/diagram").permitAll()
                        .requestMatchers("/api/diagram/**").permitAll()
                        .requestMatchers("/api/**").permitAll()

                        // Bejelentkezett felhasználók (USER és ADMIN)
                        .requestMatchers("/rendelesek", "/uzenet", "/messages/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/uzenet/**").hasAnyRole("USER", "ADMIN")

                        // Csak ADMIN
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/crud/**").hasRole("ADMIN")  // Csak ADMIN

                        // MINDIG A VÉGÉN: Minden más bejelentkezést igényel
                        .anyRequest().authenticated())
                        .csrf(csrf -> csrf
                                .ignoringRequestMatchers("/api/**")  // ← CSRF KIKAPCSOLÁSA AZ API-NÁL!
                        )
                        .formLogin(form -> form
                                .loginPage("/login")
                                .defaultSuccessUrl("/", true)
                                .permitAll()
                        )
                        .logout(logout -> logout
                                .logoutUrl("/logout")
                                .logoutSuccessUrl("/login?logout")
                                .permitAll()
                        );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);
        authBuilder.userDetailsService(userDetailsService)
                .passwordEncoder(passwordEncoder());
        return authBuilder.build();
    }
}