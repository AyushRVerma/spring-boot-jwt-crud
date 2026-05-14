package com.crud.CRUD.config;
import com.crud.CRUD.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity// Tells Spring to run this file on startup
public class SecConfig {


    private final JwtFilter jwtFilter;

    // Constructor Injection (We use this instead of @Autowired)
    public SecConfig( JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        // Public APIs
                        .requestMatchers(
                                "/org/register","/org/login"
                        ).permitAll()

                        // All other APIs require authentication
                        .anyRequest().authenticated()
                )


                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // 1. Tell Spring how to find users in YOUR specific database
//    @Bean
//    public CuserDetailsService userDetailsService() {
//        return username -> {
//            Users rawUser = userRepo.findByUsername(username)
//                    .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//            return new userprincipal(rawUser);
//        };
//    }

    // 2. The Authentication Provider (The engine that checks passwords)
    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
    PasswordEncoder passwordEncoder) {




        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();

        // Now we just pass the parameter variables (no parentheses needed here)
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);

        return authProvider;
    }

    // 3. The Authentication Manager (The boss that routes login requests)
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // 4. The Password Encoder (To encrypt passwords before saving to DB)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}