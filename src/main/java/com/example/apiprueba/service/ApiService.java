package com.example.apiprueba.service;

import org.springframework.stereotype.Service;

import com.example.apiprueba.models.OrdenRequest;
import com.example.apiprueba.models.OrdeneEntity;
import com.example.apiprueba.models.ProductoEntity;
import com.example.apiprueba.models.ProductoRequest;
import com.example.apiprueba.repository.OrdenRepositorio;
import com.example.apiprueba.repository.ProductoRepositorio;

@Service
public class ApiService {
	
	private ProductoRepositorio repoProduct;
	private OrdenRepositorio repoOrden;

	public ApiService(ProductoRepositorio repoProduct,OrdenRepositorio repoOrden) {
		super();
		this.repoProduct = repoProduct;
		this.repoOrden = repoOrden;
	}
	 
	public OrdeneEntity crearOrden(OrdenRequest request) {
		
		OrdeneEntity orden = new OrdeneEntity(request.ordenId(),request.sucursalId(),request.date(),request.total());
		return repoOrden.save(orden);
		
		
	}
	
	public ProductoEntity actualizarProducto(ProductoRequest request) {
		
		ProductoEntity product = repoProduct.findByCodigo(request.codigo());
		if(product != null) {
			product.setPrecio(request.precio());
			return repoProduct.save(product);
		}
		return product;
		
		
	}
	
	
	public OrdeneEntity consultaOrden(Long id) {

		return repoOrden.findById(id).orElse(null);
		
	}
	
	

}
