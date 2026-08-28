package org.example.practicamongodb.services.impl;

import lombok.AllArgsConstructor;
import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.UsuarioResponseDTO;
import org.example.practicamongodb.exceptions.CambioContrasenaMuyRecienteException;
import org.example.practicamongodb.exceptions.ContrasenaRepetidaException;
import org.example.practicamongodb.repositories.PasswordRepository;
import org.example.practicamongodb.services.PasswordService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class PasswordServiceImpl implements PasswordService {

    private PasswordRepository repository;
    private PasswordEncoder passwordEncoder;

    @Override
    public List<Password> findAllByUsuario(Usuario usuario) {
        return repository.findTop5ByUsuarioOrderByFechaCreacionDesc(usuario);
    }



    public void crearContrasena(Usuario usuario, String password){
        String encriptada = passwordEncoder.encode(password);

        repository.save(new Password(
                encriptada,
                LocalDateTime.now(),
                usuario
        ));

    }


    @Override
    public UsuarioResponseDTO updateContrasena(Usuario usuario, String password) {
        Password actual = findActualByUsuario(usuario);
        long segundosDesdeUltimoCambio = Duration.between(actual.getFechaCreacion(), LocalDateTime.now()).getSeconds();

        if (segundosDesdeUltimoCambio < 120) {
            throw new CambioContrasenaMuyRecienteException("Debes esperar al menos 2 minutos antes de volver a cambiar tu contrasena");
        }

        List<Password> contrasenasPasadas = findAllByUsuario(usuario);

        for(Password p : contrasenasPasadas){
            if(passwordEncoder.matches(password, p.getPassword())){
                throw new ContrasenaRepetidaException("tu nueva contrasena no puede ser la misma que tus" +
                        "5 contrasenas anteriores");
            }
        }

        String passwordEncriptada = passwordEncoder.encode(password);

        repository.save(new Password(
                passwordEncriptada,
                LocalDateTime.now(),
                usuario
        ));

        return new UsuarioResponseDTO(usuario.getEmail(), usuario.getNombre(), "Tu contrasena fue actualizada exitosamente");
    }

    @Override
    public Password findActualByUsuario(Usuario usuario) {
        return repository.findFirstByUsuarioOrderByFechaCreacionDesc(usuario);
    }
}
