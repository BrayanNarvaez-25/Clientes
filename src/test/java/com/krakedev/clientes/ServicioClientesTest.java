package com.krakedev.clientes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.krakdedev.clientes.entidades.Cliente;
import com.krakedev.clientes.servicios.ServicioClientes;

public class ServicioClientesTest {

    private ServicioClientes servicio;

    @BeforeEach
    public void setUp() {
        servicio = new ServicioClientes();
    }

    @Test
    public void testCrearClienteNuevoConEmail() {
        Cliente c = new Cliente("123", "Juan", "Perez");
        c.setEmail("juan@test.com");

        Cliente resultado = servicio.crearCliente(c);

        assertNotNull(resultado);
        assertEquals("123", resultado.getCedula());
        assertEquals("juan@test.com", resultado.getEmail());
        assertEquals(1, servicio.listar().size());
    }

    @Test
    public void testCrearClienteDuplicado() {
        Cliente c1 = new Cliente("123", "Juan", "Perez");
        c1.setEmail("juan@test.com");

        Cliente c2 = new Cliente("123", "Pedro", "Lopez");
        c2.setEmail("pedro@test.com");

        servicio.crearCliente(c1);
        Cliente resultado = servicio.crearCliente(c2);

        assertNull(resultado);
        assertEquals(1, servicio.listar().size());
    }

    @Test
    public void testBuscarPorCedulaExistente() {
        Cliente c = new Cliente("123", "Juan", "Perez");
        c.setEmail("juan@test.com");

        servicio.crearCliente(c);

        Cliente encontrado = servicio.buscarPorCedula("123");

        assertNotNull(encontrado);
        assertEquals("Juan", encontrado.getNombre());
        assertEquals("juan@test.com", encontrado.getEmail());
    }

    @Test
    public void testBuscarPorCedulaNoExistente() {
        Cliente encontrado = servicio.buscarPorCedula("999");
        assertNull(encontrado);
    }

    @Test
    public void testListar() {
        Cliente c1 = new Cliente("1", "A", "A");
        c1.setEmail("a@test.com");

        Cliente c2 = new Cliente("2", "B", "B");
        c2.setEmail("b@test.com");

        servicio.crearCliente(c1);
        servicio.crearCliente(c2);

        List<Cliente> lista = servicio.listar();

        assertEquals(2, lista.size());
    }

    @Test
    public void testActualizarClienteExistente() {
        Cliente original = new Cliente("123", "Juan", "Perez");
        original.setEmail("juan@test.com");
        servicio.crearCliente(original);

        Cliente actualizado = new Cliente("999", "Carlos", "Lopez");
        actualizado.setEmail("carlos@test.com");

        Cliente resultado = servicio.actualizar("123", actualizado);

        assertNotNull(resultado);
        assertEquals("123", resultado.getCedula()); // No cambia la cédula
        assertEquals("Carlos", resultado.getNombre());
        assertEquals("Lopez", resultado.getApellido());
        assertEquals("carlos@test.com", resultado.getEmail());
    }

    @Test
    public void testActualizarClienteNoExistente() {
        Cliente actualizado = new Cliente("999", "Carlos", "Lopez");
        actualizado.setEmail("carlos@test.com");

        Cliente resultado = servicio.actualizar("999", actualizado);

        assertNull(resultado);
    }

    @Test
    public void testEliminarExistente() {
        Cliente c = new Cliente("123", "Juan", "Perez");
        c.setEmail("juan@test.com");

        servicio.crearCliente(c);

        boolean eliminado = servicio.eliminar("123");

        assertTrue(eliminado);
        assertEquals(0, servicio.listar().size());
    }

    @Test
    public void testEliminarNoExistente() {
        boolean eliminado = servicio.eliminar("999");
        assertFalse(eliminado);
    }
}