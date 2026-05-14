package com.crud.CRUD;

import com.crud.CRUD.Service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JWTService jwtService;


    private final UserDetailsService userDetailsService;

    // Constructor Injection (Best practice over @Autowired)
    public JwtFilter(JWTService jwtService, UserDetailsService userDetailsService) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Skip filtering for specific auth routes if desired (Optional Optimization)
        // if (request.getServletPath().contains("/api/v1/auth")) {
        //     filterChain.doFilter(request, response);
        //     return;
        // }

        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username; // or username

        // 2. Check if the Authorization header is missing or doesn't start with "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            // 3. Extract the JWT token (Removing "Bearer " which is 7 chars)
            jwt = authHeader.substring(7);

            // 4. Extract the username/email from the token
            username = jwtService.extractUsername(jwt);

            // 5. If we have a user and they aren't authenticated yet in this request
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // Fetch user from the database
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

                // 6. Validate the token mathematically and check expiration
                if (jwtService.isTokenValid(jwt, userDetails)) {

                    // 7. Create the Spring Security authentication token
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null, // No credentials needed, the token proved who they are
                            userDetails.getAuthorities() // Inject roles/permissions
                    );

                    // 8. Attach request details (like IP address, session info)
                    authToken.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    // 9. Officially authenticate the user for this specific request
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            // In a strict production environment, if the token is expired or malformed,
            // the JJWT library throws an exception here.
            // We catch it so the app doesn't crash, and let the request continue as "unauthenticated".
            // Spring Security will then block them and return a 403 Forbidden.
            System.out.println("JWT Verification failed: " + e.getMessage());
        }

        // 10. Always pass the request down the chain!
        filterChain.doFilter(request, response);
    }
}