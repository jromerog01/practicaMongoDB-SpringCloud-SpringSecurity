package org.example.practicamongodb.services.impl;

import org.example.practicamongodb.dto.AddProductoCarritoDTO;
import org.example.practicamongodb.dto.external.ProductoResponseDTO;
import org.example.practicamongodb.exceptions.SkuInvalidoException;
import org.example.practicamongodb.models.Producto;
import org.example.practicamongodb.services.CarritoService;
import org.example.practicamongodb.services.CatalogoProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarritoServiceImpl implements CarritoService {

    private final List<Producto> carrito = new ArrayList<>();

    @Autowired
    private CatalogoProductosService catalogoService;

    @Override
    public List<Producto> getCarrito() {
        return carrito;
    }

    //Pendiente: QUE HACER SI NO ENCUENTRA EL PRODUCTO CON EL SKU EN EL CATALOGO
    @Override
    public List<Producto> addProducto(AddProductoCarritoDTO p) {
        ProductoResponseDTO producto = catalogoService.findBySku(p.sku());

        Producto buscado = null;

        for(Producto pd : carrito){
            if(pd.getSku().equals(producto.sku())){
                buscado = pd;
                break;
            }
        }

        if(buscado != null){
            buscado.setCantidad(buscado.getCantidad() + p.cantidad());
            buscado.setPrecio(buscado.getPrecio() + (producto.precio() * p.cantidad()));
        } else {
            carrito.add(new Producto(
                    producto.sku(),
                    producto.nombre(),
                    producto.precio() * p.cantidad(),
                    producto.categoria(),
                    p.cantidad()));
        }

        return carrito;
    }

    @Override
    public List<Producto> removeProducto(String sku) {
        Producto p = findBySku(sku);
        carrito.remove(p);

        return carrito;
    }


    private Producto findBySku(String sku){
        for(Producto p : carrito){
            if(p.getSku().equals(sku)){
                return p;
            }
        }
        throw new SkuInvalidoException("No hay ningun producto en el carrito con ese sku");
    }
    
}
