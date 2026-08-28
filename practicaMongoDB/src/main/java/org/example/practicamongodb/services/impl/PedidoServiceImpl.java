package org.example.practicamongodb.services.impl;

import org.example.practicamongodb.clients.CatalogoFeignClient;
import org.example.practicamongodb.documents.Pedido;
import org.example.practicamongodb.documents.Usuario;
import org.example.practicamongodb.dto.PedidoRequestDTO;
import org.example.practicamongodb.exceptions.SinProductosException;
import org.example.practicamongodb.models.Producto;
import org.example.practicamongodb.repositories.PedidoRepository;
import org.example.practicamongodb.services.CarritoService;
import org.example.practicamongodb.services.PedidoService;
import org.example.practicamongodb.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository repository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private CatalogoFeignClient catalogo;

    @Autowired
    private CarritoService carritoService;

    public List<Pedido> findAll(){
        return (List<Pedido>) repository.findAll();
    }

    public Pedido findById(String id){
        Optional<Pedido> optional = repository.findById(id);

        if (optional.isPresent()){
            return optional.get();
        }
        throw new IllegalArgumentException("El id proporcionado es invalido");

    }

    public Pedido save(PedidoRequestDTO p){
        if(carritoService.getCarrito().isEmpty()){
            throw new SinProductosException("No se puede guardar un pedido si no hay productos en el");
        }

        Producto[] productos = carritoService.getCarrito().toArray(new Producto[0]);
        Usuario gestor = usuarioService.findById(p.idGestor());

        Pedido pedido = new Pedido(
                p.nombre(),
                p.email(),
                p.estatus(),
                p.direccion(),
                p.contacto(),
                productos,
                gestor
        );


        return repository.save(pedido);

    }





}
