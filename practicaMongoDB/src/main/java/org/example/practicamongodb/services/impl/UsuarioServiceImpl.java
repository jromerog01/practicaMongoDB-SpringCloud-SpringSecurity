package org.example.practicamongodb.services.impl;

import lombok.AllArgsConstructor;
import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.UsuarioRequestDTO;
import org.example.practicamongodb.dto.UsuarioResponseDTO;
import org.example.practicamongodb.models.enums.Rol;
import org.example.practicamongodb.repositories.UsuarioRepository;
import org.example.practicamongodb.services.UsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private UsuarioRepository repository;
    private PasswordEncoder passwordEncoder;
    private PasswordServiceImpl passwordService;

    @Override
    public List<Usuario> findAll() {
        return (List<Usuario>) repository.findAll();
    }

    @Override
    public Usuario findById(String id) {
        Optional<Usuario> optional = repository.findById(id);

        if(optional.isPresent()){
            return optional.get();
        }
        throw new IllegalArgumentException("El id ingresado no es valido");

    }

    @Override
    public UsuarioResponseDTO save(UsuarioRequestDTO usuario) {
        Usuario newUsuario = repository.save(Usuario.builder()
                .nombre(usuario.nombre())
                .email(usuario.email())
//                .password(passwordEncoder.encode(usuario.password()))
                .rol(Rol.USUARIO)
                .build());

        passwordService.crearContrasena(newUsuario, usuario.password());

        return new UsuarioResponseDTO(newUsuario.getEmail(), newUsuario.getNombre(), "Usuario creado con exito");
    }

    @Override
    public UsuarioResponseDTO updateContrasena(String nuevaContrasena) throws AccessDeniedException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            throw new AccessDeniedException("No hay usuario autenticado");
        }

        String email = auth.getName(); // el "subject" del JWT

        return passwordService.updateContrasena(findByEmail(email), nuevaContrasena);
    }

    private Usuario findByEmail(String email) {
        Optional<Usuario> usuario = repository.findByEmail(email);

        if(usuario.isPresent()){
            return usuario.get();
        }

        throw new IllegalArgumentException("no hay email valido");
    }

    public List<Password> verContrasenas(){
        String usuario = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario u = findByEmail(usuario);

        return passwordService.findAllByUsuario(u);
    }
}
