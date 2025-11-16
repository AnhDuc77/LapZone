package com.lapzone.lapzone.config;

import com.lapzone.lapzone.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.http.HttpMethod;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthFilter;
    private final UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products").permitAll() // GET all products
                .requestMatchers(HttpMethod.GET, "/api/products/{id}").permitAll() // GET product by id
                .requestMatchers(HttpMethod.GET, "/api/products/category/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/brand/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/search").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/filter").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/featured").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/products/bestselling").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/products/**").hasRole("ADMIN") // POST require ADMIN
                .requestMatchers(HttpMethod.PUT, "/api/products/**").hasRole("ADMIN") // PUT require ADMIN
                .requestMatchers(HttpMethod.DELETE, "/api/products/**").hasRole("ADMIN") // DELETE require ADMIN
                .requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll() // GET categories public
                .requestMatchers(HttpMethod.POST, "/api/categories/**").hasRole("ADMIN") // POST require ADMIN
                .requestMatchers(HttpMethod.PUT, "/api/categories/**").hasRole("ADMIN") // PUT require ADMIN
                .requestMatchers(HttpMethod.DELETE, "/api/categories/**").hasRole("ADMIN") // DELETE require ADMIN
                .requestMatchers(HttpMethod.GET, "/api/brands/**").permitAll() // GET brands public
                .requestMatchers(HttpMethod.POST, "/api/brands/**").hasRole("ADMIN") // POST require ADMIN
                .requestMatchers(HttpMethod.PUT, "/api/brands/**").hasRole("ADMIN") // PUT require ADMIN
                .requestMatchers(HttpMethod.DELETE, "/api/brands/**").hasRole("ADMIN") // DELETE require ADMIN
                .requestMatchers("/api/public/**").permitAll()
                .requestMatchers("/api/contact").permitAll() // Contact form public
                .requestMatchers("/api/support").permitAll() // Support form public
                .requestMatchers("/api/addresses/provinces", "/api/addresses/districts/**", "/api/addresses/wards/**").permitAll()
                .requestMatchers("/api/orders/track/**").permitAll() // Cho phép tra cứu đơn hàng không cần đăng nhập
                .requestMatchers("/api/orders/admin/**").hasRole("ADMIN") // Admin order management
                .requestMatchers("/api/oauth2/**").permitAll()
                .requestMatchers("/oauth2/**").permitAll() // OAuth2 login flow
                .requestMatchers("/verify-email", "/reset-password").permitAll() // Email verification and password reset links
                .requestMatchers("/uploads/**").permitAll() // Static file uploads (read-only)
                .requestMatchers(HttpMethod.POST, "/api/upload/avatar").authenticated() // Users can upload their own avatar
                .requestMatchers(HttpMethod.POST, "/api/upload/**").hasRole("ADMIN") // Other upload files require ADMIN
                .requestMatchers(HttpMethod.PUT, "/api/upload/**").hasRole("ADMIN") // Update uploads require ADMIN
                .requestMatchers("/api/upload/**").authenticated() // All other upload endpoints require authentication
                .requestMatchers(HttpMethod.GET, "/api/users/me").authenticated() // Users can get their own profile
                .requestMatchers(HttpMethod.PUT, "/api/users/me").authenticated() // Users can update their own profile
                .requestMatchers(HttpMethod.GET, "/api/users").hasRole("ADMIN") // List users require ADMIN
                .requestMatchers(HttpMethod.POST, "/api/users").hasRole("ADMIN") // Create user require ADMIN
                .requestMatchers(HttpMethod.GET, "/api/users/{id}").hasRole("ADMIN") // Get user by id require ADMIN
                .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasRole("ADMIN") // Delete user require ADMIN
                .requestMatchers("/api/cart/**").authenticated() // Cart endpoints require authentication
                .requestMatchers("/api/orders").authenticated() // User orders require authentication
                .requestMatchers("/api/orders/{orderId}").authenticated() // User order details require authentication
                .requestMatchers("/api/addresses/my-addresses").authenticated() // User addresses require authentication
                .requestMatchers("/api/addresses").authenticated() // Address CRUD require authentication
                .requestMatchers("/api/stats/**").hasRole("ADMIN") // Stats endpoints require ADMIN
                .anyRequest().authenticated()
            )
            .oauth2Login(oauth2 -> oauth2
                .defaultSuccessUrl("/api/oauth2/success", true)
                .failureUrl("/api/auth/login?error=oauth2_failed")
            )
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED) // OAuth2 cần session
            )
            .authenticationProvider(authenticationProvider())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173", "http://localhost:3000"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


