
package com.cine.cineluciernaga;

import com.cine.cineluciernaga.security.UsuarioDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UsuarioDetailsService usuarioDetailsService) throws Exception {

        http
            .userDetailsService(usuarioDetailsService)

            .authorizeHttpRequests(auth -> auth

                // Páginas públicas
                .requestMatchers(
                        "/",
                        "/peliculas/cartelera",
                        "/css/**",
                        "/js/**"
                ).permitAll()

                // Administración exclusiva para ADMIN
                .requestMatchers(
                        "/admin/**",
                        "/peliculas/**",
                        "/funciones/**",
                        "/reservas/listado",
                        "/usuarios/**"
                ).hasRole("ADMIN")

                // Páginas exclusivas para usuarios
                .requestMatchers(
                        "/cliente/**",
                        "/reservas/mis-reservas",
                        "/reservas/nueva",
                        "/reservas/crear",
                        "/reservas/cancelar"
                ).hasRole("USUARIO")

                // Las demás rutas requieren iniciar sesión
                .anyRequest().authenticated()
            )

            // Inicio de sesión
            .formLogin(form -> form

                .successHandler((request, response, authentication) -> {

                    if (authentication.getAuthorities().stream()
                            .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {

                        response.sendRedirect("/admin/inicio");

                    } else {

                        response.sendRedirect("/cliente/inicio");
                    }
                })

                .permitAll()
            )

            // Cerrar sesión
            .logout(logout -> logout
                .logoutSuccessUrl("/")
                .permitAll()
            );

        return http.build();
    }
}
