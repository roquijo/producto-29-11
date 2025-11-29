package com.devsenior.co.producto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devsenior.co.producto.model.ProductoEntiy;

@Repository
public interface IProductoRepository extends JpaRepository<ProductoEntiy, Integer>{
}
