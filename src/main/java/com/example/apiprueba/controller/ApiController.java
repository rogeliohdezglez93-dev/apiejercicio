package com.example.apiprueba.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.apiprueba.models.ApiResponse;
import com.example.apiprueba.models.OrdenRequest;
import com.example.apiprueba.models.OrdeneEntity;
import com.example.apiprueba.models.ProductoEntity;
import com.example.apiprueba.models.ProductoRequest;
import com.example.apiprueba.service.ApiService;

@RestController
@RequestMapping("/api")
public class ApiController {
	
	private ApiService service;
	
	public ApiController(ApiService service) {
		super();
		this.service = service;
	}

	private final static Logger log = LoggerFactory.getLogger(ApiController.class);
	
	@PostMapping("/orden/crear")
	public ApiResponse<OrdeneEntity> crearOrden(@RequestBody OrdenRequest request) {
		
		long start = System.nanoTime();
		
		log.info("servicio Post crear producto");
		
		OrdeneEntity orden = service.crearOrden(request);
		ApiResponse<OrdeneEntity> resp = new ApiResponse("exito",true,orden);
		long end = System.nanoTime();
        long durationMs = (end - start) / 1_000_000;
        log.info("tiempo de ejecucion {} ms",durationMs);
		
		return resp;
		
	}
	
	
	@PutMapping("/producto/update")
	public ApiResponse<ProductoEntity> actualizarProducto(@RequestBody ProductoRequest requestProduct) {
		
		long start = System.nanoTime();
		log.info("servicio Put actualizar producto");
		
		
		
		ProductoEntity producto = service.actualizarProducto(requestProduct);
		ApiResponse<ProductoEntity> resp = new ApiResponse("exito",true,producto);
		long end = System.nanoTime();
        long durationMs = (end - start) / 1_000_000;
        log.info("tiempo de ejecucion {} ms",durationMs);
		
		return resp;
		
	}
	
	
	@GetMapping("/orden/consulta/{id}")
	public ApiResponse<ProductoEntity> consultaOrden(@PathVariable("id") Long id) {
		
		long start = System.nanoTime();
		log.info("servicio GET consulta orden de compra");
		
		
		
		OrdeneEntity orden = service.consultaOrden(id);
		ApiResponse<ProductoEntity> resp = new ApiResponse("exito",true,orden);
		long end = System.nanoTime();
        long durationMs = (end - start) / 1_000_000;
        log.info("tiempo de ejecucion {} ms",durationMs);
		
		return resp;
		
	}

}
