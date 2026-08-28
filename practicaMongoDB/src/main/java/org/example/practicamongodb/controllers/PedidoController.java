package org.example.practicamongodb.controllers;

import jakarta.validation.Valid;
import org.example.practicamongodb.clients.CatalogoFeignClient;
import org.example.practicamongodb.documents.Pedido;
import org.example.practicamongodb.dto.PedidoRequestDTO;
import org.example.practicamongodb.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @GetMapping
    public List<Pedido> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Pedido findById(@PathVariable String id){
        return service.findById(id);
    }

    @PostMapping
    public Pedido save (@Valid @RequestBody PedidoRequestDTO pedido){
        return service.save(pedido);
    }

}
