package com.example.apiprueba.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class OrdeneEntity {
	
	@Id
	private Long ordenId;
	private Long sucursalId;
	private String fecha;
	private double total;
	
	
	
	
	public OrdeneEntity() {
		super();
	}
	public OrdeneEntity(Long ordenId, Long sucursalId, String fecha, double total) {
		this.ordenId = ordenId;
		this.sucursalId = sucursalId;
		this.fecha = fecha;
		this.total = total;
	}
	public Long getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(Long ordenId) {
		this.ordenId = ordenId;
	}
	public Long getSucursalId() {
		return sucursalId;
	}
	public void setSucursalId(Long sucursalId) {
		this.sucursalId = sucursalId;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	
	
	
	

}
