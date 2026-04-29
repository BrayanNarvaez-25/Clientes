package com.krakedev.clientes;

// Importaciones de JUnit para validaciones (asserts)
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

// Anotaciones de JUnit 5
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Import de la entidad Cliente
import com.krakdedev.clientes.entidades.Cliente;
import com.krakedev.clientes.servicios.ServicioClientes;

// Clase de pruebas para ServicioClientes
public class ServicioClientesTest {

    // Variable que contendrá el servicio a probar
    private ServicioClientes servicio;

    // Este método se ejecuta ANTES de cada test
    @BeforeEach
    public void setUp() {
        // Se crea una nueva instancia limpia del servicio
        servicio = new ServicioClientes();
    }

    // Prueba: crear un cliente nuevo correctamente
    @Test
    public void testCrearClienteNuevo() {
        // Se crea un cliente de prueba
        Cliente c = new Cliente("123", "Juan", "Perez");

        // Se llama al método a probar
        Cliente resultado = servicio.crearCliente(c);

        // Verifica que el resultado NO sea null
        assertNotNull(resultado);

        // Verifica que la cédula sea la esperada
        assertEquals("123", resultado.getCedula());

        // Verifica que ahora hay 1 cliente en la lista
        assertEquals(1, servicio.listar().size());
    }

    // Prueba: no permitir clientes duplicados
    @Test
    public void testCrearClienteDuplicado() {
        // Primer cliente
        Cliente c1 = new Cliente("123", "Juan", "Perez");

        // Segundo cliente con la misma cédula
        Cliente c2 = new Cliente("123", "Pedro", "Lopez");

        // Se agrega el primero
        servicio.crearCliente(c1);

        // Se intenta agregar el duplicado
        Cliente resultado = servicio.crearCliente(c2);

        // Debe retornar null porque ya existe
        assertNull(resultado);

        // La lista debe seguir teniendo solo 1 elemento
        assertEquals(1, servicio.listar().size());
    }

    // Prueba: buscar cliente existente
    @Test
    public void testBuscarPorCedulaExistente() {
        // Se crea y guarda un cliente
        Cliente c = new Cliente("123", "Juan", "Perez");
        servicio.crearCliente(c);

        // Se busca por cédula
        Cliente encontrado = servicio.buscarPorCedula("123");

        // Verifica que sí se encontró
        assertNotNull(encontrado);

        // Verifica que el nombre coincida
        assertEquals("Juan", encontrado.getNombre());
    }

    // Prueba: buscar cliente que no existe
    @Test
    public void testBuscarPorCedulaNoExistente() {
        // Se busca una cédula inexistente
        Cliente encontrado = servicio.buscarPorCedula("999");

        // Debe retornar null
        assertNull(encontrado);
    }

    // Prueba: listar clientes
    @Test
    public void testListar() {
        // Se agregan dos clientes
        servicio.crearCliente(new Cliente("1", "A", "A"));
        servicio.crearCliente(new Cliente("2", "B", "B"));

        // Se obtiene la lista
        List<Cliente> lista = servicio.listar();

        // Se verifica que haya 2 elementos
        assertEquals(2, lista.size());
    }

    // Prueba: actualizar cliente existente
    @Test
    public void testActualizarExistente() {
        // Se crea cliente original
        Cliente c = new Cliente("123", "Juan", "Perez");
        servicio.crearCliente(c);

        // Nuevo objeto con datos actualizados
        Cliente actualizado = new Cliente("123", "Carlos", "Lopez");

        // Se ejecuta la actualización
        Cliente resultado = servicio.actualizar("123", actualizado);

        // Verifica que el cliente sí existe
        assertNotNull(resultado);

        // Verifica que los datos fueron actualizados
        assertEquals("Carlos", resultado.getNombre());
        assertEquals("Lopez", resultado.getApellido());
    }

    // Prueba: actualizar cliente que no existe
    @Test
    public void testActualizarNoExistente() {
        // Cliente con cédula inexistente
        Cliente actualizado = new Cliente("999", "Carlos", "Lopez");

        // Se intenta actualizar
        Cliente resultado = servicio.actualizar("999", actualizado);

        // Debe retornar null
        assertNull(resultado);
    }

    // Prueba: eliminar cliente existente
    @Test
    public void testEliminarExistente() {
        // Se crea cliente
        Cliente c = new Cliente("123", "Juan", "Perez");
        servicio.crearCliente(c);

        // Se elimina
        boolean eliminado = servicio.eliminar("123");

        // Debe ser true (sí se eliminó)
        assertTrue(eliminado);

        // La lista debe quedar vacía
        assertEquals(0, servicio.listar().size());
    }

    // Prueba: eliminar cliente que no existe
    @Test
    public void testEliminarNoExistente() {
        // Se intenta eliminar algo que no existe
        boolean eliminado = servicio.eliminar("999");

        // Debe ser false
        assertFalse(eliminado);
    }
}