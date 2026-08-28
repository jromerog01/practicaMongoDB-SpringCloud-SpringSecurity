package org.example.practicamongodb.services;

import org.example.practicamongodb.documents.Pedido;
import org.example.practicamongodb.dto.PedidoRequestDTO;
import org.example.practicamongodb.repositories.PedidoRepository;

import java.util.List;

public interface PedidoService {

    List<Pedido> findAll();
    Pedido findById(String id);
    Pedido save(PedidoRequestDTO pedido);

}
