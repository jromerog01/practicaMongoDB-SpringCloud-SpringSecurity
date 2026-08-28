package org.example.catalogoproductosapi.services;

import org.example.catalogoproductosapi.documents.Producto;
import org.example.catalogoproductosapi.dtos.ProductoSaveDTO;
import org.example.catalogoproductosapi.exceptions.IdInvalidoException;
import org.example.catalogoproductosapi.exceptions.SkuInvalidoException;
import org.example.catalogoproductosapi.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository repository;

    @Override
    public Producto findById(String id) {
        Optional<Producto> producto = repository.findById(id);

        if(producto.isPresent()){
            return producto.get();
        }
        throw new IdInvalidoException("El id del producto ingresado no es valido, intenta nuevamente");
    }

    @Override
    public List<Producto> findAll() {
        return (List<Producto>) repository.findAll();
    }

    @Override
    public Producto save(ProductoSaveDTO p) {
        return repository.save(new Producto(
                p.sku(),
                p.nombre(),
                p.precio(),
                p.categoria()
        ));
    }

    @Override
    public Producto findBySku(String sku) {
        Optional<Producto> producto = repository.findBySku(sku);

        if(producto.isPresent()){
            return producto.get();
        }
        throw new SkuInvalidoException("No hay ningun producto con el SKU ingresado");
    }
}
