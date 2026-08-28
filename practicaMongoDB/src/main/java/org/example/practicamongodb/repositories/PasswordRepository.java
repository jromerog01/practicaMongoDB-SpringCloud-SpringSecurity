package org.example.practicamongodb.repositories;

import org.example.practicamongodb.documents.Password;
import org.example.practicamongodb.documents.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface PasswordRepository extends CrudRepository<Password, String> {

    List<Password> findTop5ByUsuarioOrderByFechaCreacionDesc(Usuario usuario);

    Password findFirstByUsuarioOrderByFechaCreacionDesc(Usuario usuario);
}
