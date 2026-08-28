package org.example.practicamongodb.repositories;

import org.example.practicamongodb.documents.Pedido;
import org.example.practicamongodb.models.Direccion;
import org.springframework.data.repository.CrudRepository;

public interface PedidoRepository extends CrudRepository<Pedido, String> {




}
