
package com.olimpogym.olimpo.controller;

import com.olimpogym.olimpo.entity.Cliente;
import com.olimpogym.olimpo.service.ClienteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.listarClientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Integer id) {

        Optional<Cliente> cliente = clienteService.buscarPorId(id);

        if (cliente.isPresent()) {
            return ResponseEntity.ok(cliente.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Cliente> guardarCliente(@RequestBody Cliente cliente) {

        Cliente nuevoCliente = clienteService.guardarCliente(cliente);

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(
            @PathVariable Integer id,
            @RequestBody Cliente datosCliente) {

        Optional<Cliente> clienteEncontrado = clienteService.buscarPorId(id);

        if (clienteEncontrado.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Cliente cliente = clienteEncontrado.get();

        cliente.setNombre(datosCliente.getNombre());
        cliente.setApellido(datosCliente.getApellido());
        cliente.setDocumento(datosCliente.getDocumento());
        cliente.setTelefono(datosCliente.getTelefono());
        cliente.setCorreo(datosCliente.getCorreo());

        Cliente actualizado = clienteService.guardarCliente(cliente);

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {

        Optional<Cliente> cliente = clienteService.buscarPorId(id);

        if (cliente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        clienteService.eliminarCliente(id);

        return ResponseEntity.noContent().build();
    }
}
