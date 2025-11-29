package com.devsenior.co.producto.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.devsenior.co.producto.model.ProductoEntiy;
import com.devsenior.co.producto.repository.IProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private IProductoRepository productoRepository;

    // CREATE - Crear un nuevo producto
    public ProductoEntiy crearProducto(ProductoEntiy producto) {
        return productoRepository.save(producto);
    }

    // READ - Obtener todos los productos
    public List<ProductoEntiy> obtenerTodosLosProductos() {
        return productoRepository.findAll();
    }

    // READ - Obtener un producto por ID
    public Optional<ProductoEntiy> obtenerProductoPorId(int id) {
        return productoRepository.findById(id);
    }

    // UPDATE - Actualizar un producto existente
    public ProductoEntiy actualizarProducto(int id, ProductoEntiy productoActualizado) {
        Optional<ProductoEntiy> productoExistente = productoRepository.findById(id);
        
        if (productoExistente.isPresent()) {
            ProductoEntiy producto = productoExistente.get();
            producto.setNombre(productoActualizado.getNombre());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setCantidad(productoActualizado.getCantidad());
            producto.setDescripcion(productoActualizado.getDescripcion());
            return productoRepository.save(producto);
        }
        return null;
    }

    // DELETE - Eliminar un producto por ID
    public boolean eliminarProducto(int id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Método adicional: Verificar si existe un producto
    public boolean existeProducto(int id) {
        return productoRepository.existsById(id);
    }
}
