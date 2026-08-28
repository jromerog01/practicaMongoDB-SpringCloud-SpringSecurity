package org.example.catalogoproductosapi.repositories;

import org.example.catalogoproductosapi.documents.Producto;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends CrudRepository<Producto, String> {
    
    Optional<Producto> findBySku(String sku);

}


