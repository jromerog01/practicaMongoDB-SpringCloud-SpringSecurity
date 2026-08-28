package org.example.practicamongodb.controllers;

import jakarta.validation.Valid;
import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.UpdateContrasenaRequestDTO;
import org.example.practicamongodb.dto.UsuarioRequestDTO;
import org.example.practicamongodb.dto.UsuarioResponseDTO;
import org.example.practicamongodb.services.PasswordService;
import org.example.practicamongodb.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @Autowired
    private PasswordService passwordService;

    @GetMapping
    public List<Usuario> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Usuario findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    public UsuarioResponseDTO save(@Valid @RequestBody UsuarioRequestDTO usuario){
        return service.save(usuario);
    }

    @PostMapping("/cambioPassword")
    public UsuarioResponseDTO updateContrasena(@RequestBody UpdateContrasenaRequestDTO nueva) throws AccessDeniedException {
        return service.updateContrasena(nueva.nueva());
    }

    @GetMapping("/verPasswords")
    public List<Password> verPasswords(){
        return service.verContrasenas();
    }




}
