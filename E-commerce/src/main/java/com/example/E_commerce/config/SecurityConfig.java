package com.example.E_commerce.config;

import com.example.E_commerce.service.CustomerUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CustomerUserDetailsService userDetailsService;


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider authProvider =
                new DaoAuthenticationProvider();

        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());

        return authProvider;
    }


    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        // =========================
                        // 🔓 PUBLIC
                        // =========================
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(
                                "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()





                                .requestMatchers("/uploads/**").permitAll()

                                .requestMatchers("/api/products/add/**")
                                .hasRole("ADMIN")

                                .requestMatchers("/api/products/update/**")
                                .hasRole("ADMIN")

                                .requestMatchers("/api/products/delete/**")
                                .hasRole("ADMIN")


                                .requestMatchers("/api/products/all").permitAll()
                                .requestMatchers("/api/products/{id}").permitAll()



                        .requestMatchers("/api/cart/**")
                        .hasRole("CUSTOMER")




                        .requestMatchers("/api/orders/all")
                        .hasRole("ADMIN")

                        .requestMatchers("/api/orders/status/**")
                        .hasRole("ADMIN")




                        .requestMatchers("/api/orders/place/**")
                        .hasRole("CUSTOMER")

                        .requestMatchers("/api/orders/my/**")
                        .hasRole("CUSTOMER")

                        .requestMatchers("/api/orders/items/**")
                        .hasRole("CUSTOMER")

                        .requestMatchers("/api/address/**").hasRole("CUSTOMER")

                        .requestMatchers("/api/payment/**").hasRole("CUSTOMER")




                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring()
                .requestMatchers("/uploads/**");
    }
}