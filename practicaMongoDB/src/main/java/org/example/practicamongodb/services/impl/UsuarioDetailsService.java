package org.example.practicamongodb.services.impl;

import lombok.AllArgsConstructor;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.repositories.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UsuarioDetailsService implements UserDetailsService {

    private UsuarioRepository repository;
    private PasswordServiceImpl passwordService;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = repository.findByEmail(username).orElseThrow();

        return User.builder()
                .username(usuario.getEmail())
                // solo tiene que jalar la mas reciente del usuario
                .password(passwordService.findActualByUsuario(usuario).getPassword())
                .roles(usuario.getRol().name())
                .build();
    }
}
