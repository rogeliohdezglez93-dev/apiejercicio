package com.example.apiprueba.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductoEntity {
	
	@Id
	private Long productoId;
	private Long ordenId;
	private String codigo;
	private String descripcion;
	private double precio;
	
	
	
	
	public ProductoEntity() {
		super();
	}
	public ProductoEntity(Long productoId, Long ordenId, String codigo, String descripcion, double precio) {
		this.productoId = productoId;
		this.ordenId = ordenId;
		this.codigo = codigo;
		this.descripcion = descripcion;
		this.precio = precio;
	}
	public Long getProductoId() {
		return productoId;
	}
	public void setProductoId(Long productoId) {
		this.productoId = productoId;
	}
	public Long getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(Long ordenId) {
		this.ordenId = ordenId;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	

}
