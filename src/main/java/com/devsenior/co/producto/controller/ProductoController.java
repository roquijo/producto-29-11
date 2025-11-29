package com.devsenior.co.producto.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.co.producto.model.ProductoEntiy;
import com.devsenior.co.producto.services.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // CREATE - Crear un nuevo producto
    @PostMapping
    public ResponseEntity<ProductoEntiy> crearProducto(@RequestBody ProductoEntiy producto) {
        try {
            ProductoEntiy nuevoProducto = productoService.crearProducto(producto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProducto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // READ - Obtener todos los productos
    @GetMapping
    public ResponseEntity<List<ProductoEntiy>> obtenerTodosLosProductos() {
        try {
            List<ProductoEntiy> productos = productoService.obtenerTodosLosProductos();
            if (productos.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
            return ResponseEntity.ok(productos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // READ - Obtener un producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductoEntiy> obtenerProductoPorId(@PathVariable int id) {
        Optional<ProductoEntiy> producto = productoService.obtenerProductoPorId(id);
        
        if (producto.isPresent()) {
            return new ResponseEntity<>(producto.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<ProductoEntiy>(HttpStatus.NOT_FOUND);
        }
    }

    // UPDATE - Actualizar un producto existente
    @PutMapping("/{id}")
    public ResponseEntity<ProductoEntiy> actualizarProducto(
            @PathVariable int id, 
            @RequestBody ProductoEntiy productoActualizado) {
        try {
            ProductoEntiy producto = productoService.actualizarProducto(id, productoActualizado);
            
            if (producto != null) {
                return ResponseEntity.ok(producto);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // DELETE - Eliminar un producto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> eliminarProducto(@PathVariable int id) {
        try {
            boolean eliminado = productoService.eliminarProducto(id);
            if (eliminado) {
                return new ResponseEntity<HttpStatus>(HttpStatus.NO_CONTENT);
            } else {
                return new ResponseEntity<HttpStatus>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<HttpStatus>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}

