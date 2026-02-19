package com.alura.productos.service;

import com.alura.productos.model.Producto;
import com.alura.productos.repository.ProductoRepositorio;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicio {
    @Autowired
    private ProductoRepositorio repositorio;

    public Producto crearProducto(Producto producto){
        repositorio.save(producto);
        return producto;
    }

    public List<Producto> listarTodos(){
        return repositorio.findAll();
    }

    public Producto buscarPorId(Long id){
        return repositorio.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));


    }

    public Producto actualizarProducto(Long id, String nombreNuevo, double precioNuevo, int cantidadNueva){
        Producto productoBuscado = repositorio.findById(id).orElse(null);
        if (productoBuscado!=null){
            productoBuscado.setNombre(nombreNuevo);
            productoBuscado.setPrecio(precioNuevo);
            productoBuscado.setStock(cantidadNueva);
            repositorio.save(productoBuscado);
            }
        return productoBuscado;
    }

    public void eliminarProducto(Long id){
        repositorio.deleteById(id);
    }
}
