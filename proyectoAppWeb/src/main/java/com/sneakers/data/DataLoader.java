package com.sneakers.data;


import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sneakers.models.Rol;
import com.sneakers.models.Usuario;
import com.sneakers.repository.IRolRepository;
import com.sneakers.repository.IUsuarioRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(
            IUsuarioRepository usuarioRepo,
            IRolRepository rolRepo,
            PasswordEncoder passwordEncoder) {
        return args -> {

            if (usuarioRepo.count() > 0) {
                System.out.println("La base de datos ya contiene datos. El DataLoader no se ejecutará.");
                return;
            }
            // Crear Rol
            Rol rol = new Rol();
            rol.setNombre("ROLE_ADMIN");
            rolRepo.save(rol);

            // Crear usuarios
            Usuario usuario1 = new Usuario();
            usuario1.setNombreCompleto("Juan Pérez");
            usuario1.setEmail("juan@example.com");
            usuario1.setUsername("admin");
            usuario1.setPassword(passwordEncoder.encode("123456"));
            usuario1.setRol(rol);

            Usuario usuario2 = new Usuario();
            usuario2.setNombreCompleto("Ana García");
            usuario2.setEmail("ana@example.com");
            usuario2.setUsername("anagarcia");
            usuario2.setPassword(passwordEncoder.encode("123456"));
            usuario2.setRol(rol);

            usuarioRepo.saveAll(List.of(usuario1, usuario2));

            System.out.println("✅ Datos iniciales cargados correctamente");
        };
    }
}