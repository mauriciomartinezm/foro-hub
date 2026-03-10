package com.alura.foro_hub.infra.config;

import com.alura.foro_hub.domain.usuario.Rol;
import com.alura.foro_hub.domain.usuario.Usuario;
import com.alura.foro_hub.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DatosInicialesConfig {

    @Bean
    public CommandLineRunner crearUsuarioAdmin(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario("admin", passwordEncoder.encode("admin123"), Rol.ADMIN);
                usuarioRepository.save(admin);
            }
        };
    }
}
