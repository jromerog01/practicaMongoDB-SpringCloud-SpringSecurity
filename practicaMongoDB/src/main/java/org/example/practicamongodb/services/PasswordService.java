package org.example.practicamongodb.services;

import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.UsuarioResponseDTO;

import java.util.List;

public interface PasswordService {

    List<Password> findAllByUsuario(Usuario usuario);
    UsuarioResponseDTO updateContrasena (Usuario usuario, String password);
    void crearContrasena(Usuario usuario, String password);
    Password findActualByUsuario(Usuario usuario);


}
