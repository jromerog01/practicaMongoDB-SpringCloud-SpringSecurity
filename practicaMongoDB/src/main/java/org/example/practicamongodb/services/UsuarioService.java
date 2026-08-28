package org.example.practicamongodb.services;

import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.UsuarioRequestDTO;
import org.example.practicamongodb.dto.UsuarioResponseDTO;

import java.nio.file.AccessDeniedException;
import java.util.List;

public interface UsuarioService {
    List<Usuario> findAll();
    Usuario findById(String id);
    UsuarioResponseDTO save(UsuarioRequestDTO usuario);

    UsuarioResponseDTO updateContrasena(String nuevaContrasena) throws AccessDeniedException;
    List<Password> verContrasenas();



    }
