package com.example.api_orcamento.controller

import com.example.api_orcamento.model.Cliente
import com.example.api_orcamento.service.ClienteService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

// @Tag agrupa os endpoints no Swagger UI sob um nome e descrição específicos
@Tag(name = "Cliente Controller", description = "Operações com cliente")

// @RestController indica que esta classe é um controlador REST
@RestController

// @RequestMapping define o prefixo base para todas as rotas desta classe
@RequestMapping("/api")

// Declaração da classe com injeção de dependência do ClienteService via construtor
class ClienteController(private val clienteService: ClienteService) {

    //adiciona documentação específica para os endpoints no Swagger
    @Operation(summary = "Listar todos os clientes")
    @GetMapping("/cliente")
    fun getAll(): List<Cliente> = clienteService.getAll()

    @Operation(summary = "Buscar cliente por ID")
    @GetMapping("/cliente/{id}")
    fun getById(@PathVariable id: Long): Cliente = clienteService.getById(id)

    @Operation(summary = "Criar um novo cliente")
    @PostMapping("/cliente")
    fun create(@RequestBody cliente: Cliente): Cliente = clienteService.create(cliente)

    @Operation(summary = "Atualizar um cliente existente")
    @PutMapping("/cliente")
    fun update(@RequestBody cliente: Cliente): String = clienteService.update(cliente)

    @Operation(summary = "Deletar um cliente")
    @DeleteMapping("/cliente/{id}")
    fun delete(@PathVariable id: Long): String = clienteService.delete(id)
}
