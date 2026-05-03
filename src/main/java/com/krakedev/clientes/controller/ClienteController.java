package com.krakedev.clientes.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakdedev.clientes.entidades.Cliente;
import com.krakedev.clientes.servicios.ServicioClientes;

@RestController

@RequestMapping("/clientes")
public class ClienteController {
		
	private final ServicioClientes servicioCLiente;
	
	public ClienteController(ServicioClientes servicioCLiente) {
		this.servicioCLiente = servicioCLiente;
	}

	@PostMapping
	public Cliente crear(@RequestBody Cliente cliente) {
		return servicioCLiente.crearCliente(cliente);
	}
	
	@GetMapping
	public List<Cliente> listar(){
		return servicioCLiente.listar();
	}
	
	@GetMapping("/{cedula}")
	public Cliente buscar(@PathVariable String cedula) {
		return servicioCLiente.buscarPorCedula(cedula);
	}
	
	@PutMapping("/{cedula}")
	public Cliente actualizar(@PathVariable String cedula, @RequestBody Cliente clienteActualizado) {
		return servicioCLiente.actualizar(cedula, clienteActualizado);
	}
	
	@DeleteMapping("/{cedula}")
	public boolean eliminar(@PathVariable String cedula) {
		return servicioCLiente.eliminar(cedula);
	}
}
