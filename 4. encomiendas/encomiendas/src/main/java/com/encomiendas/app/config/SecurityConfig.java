package com.encomiendas.app.config;

import com.encomiendas.app.config.filter.JwtTokenValidator;
import com.encomiendas.app.util.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Autowired
    private JwtUtils jwtUtils;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(csrf -> csrf.disable())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(http -> {
                    // Public endpoints
                    http.requestMatchers(HttpMethod.POST, "/auth/**").permitAll();

                    // Encomiendas
                    http.requestMatchers(HttpMethod.GET, "/api/v1/encomiendas/reporte-general").hasAnyRole("ADMINISTRADOR", "SUPERVISOR");
                    http.requestMatchers(HttpMethod.GET, "/api/v1/encomiendas/**").hasAnyRole("ADMINISTRADOR", "SUPERVISOR", "AGENTE", "OPERADOR_ALMACEN", "TRANSPORTE");
                    http.requestMatchers(HttpMethod.POST, "/api/v1/encomiendas/**").hasAnyRole("ADMINISTRADOR", "AGENTE");
                    http.requestMatchers(HttpMethod.PUT, "/api/v1/encomiendas/**").hasAnyRole("ADMINISTRADOR", "AGENTE", "OPERADOR_ALMACEN");
                    http.requestMatchers(HttpMethod.DELETE, "/api/v1/encomiendas/**").hasRole("ADMINISTRADOR");

                    // Clientes
                    http.requestMatchers(HttpMethod.GET, "/api/v1/clientes/**").hasAnyRole("ADMINISTRADOR", "SUPERVISOR", "AGENTE");
                    http.requestMatchers(HttpMethod.POST, "/api/v1/clientes/**").hasAnyRole("ADMINISTRADOR", "AGENTE");
                    http.requestMatchers(HttpMethod.PUT, "/api/v1/clientes/**").hasAnyRole("ADMINISTRADOR", "AGENTE");
                    http.requestMatchers(HttpMethod.DELETE, "/api/v1/clientes/**").hasRole("ADMINISTRADOR");

                    // Vehiculos
                    http.requestMatchers(HttpMethod.GET, "/api/v1/vehiculos/**").hasAnyRole("ADMINISTRADOR", "SUPERVISOR", "OPERADOR_ALMACEN");
                    http.requestMatchers(HttpMethod.POST, "/api/v1/vehiculos/**").hasAnyRole("ADMINISTRADOR", "OPERADOR_ALMACEN");
                    http.requestMatchers(HttpMethod.PUT, "/api/v1/vehiculos/**").hasAnyRole("ADMINISTRADOR", "OPERADOR_ALMACEN");
                    http.requestMatchers(HttpMethod.DELETE, "/api/v1/vehiculos/**").hasRole("ADMINISTRADOR");

                    http.anyRequest().denyAll();
                })
                .addFilterBefore(new JwtTokenValidator(jwtUtils), BasicAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(passwordEncoder());
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
