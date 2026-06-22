package uam.edu.ni.EcoParqueoApi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/admin/auth/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/admin/parqueos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/admin/parqueos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/admin/parqueos/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/parqueos/**").hasAnyRole("ESTUDIANTE", "SEGURIDAD", "ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/flujo/**").hasRole("SEGURIDAD")
                        .requestMatchers(HttpMethod.PUT, "/api/flujo/**").hasRole("SEGURIDAD")
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}


