package com.example.api_orcamento.controller

import com.example.api_orcamento.dto.CriarOrcamentoRequest
import com.example.api_orcamento.dto.OrcamentoResponse
import com.example.api_orcamento.model.OrcamentoDentario
import com.example.api_orcamento.service.OrcamentoDentarioService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// @RestController indica que esta classe é um controlador REST
@RestController

// Define o prefixo base para todas as rotas: /api/orcamentodentario
@RequestMapping("/api/orcamentodentario")

// Declaração da classe com injeção de dependência do serviço
class OrcamentoDentarioController(
    private val service: OrcamentoDentarioService
) {

    @PostMapping

    //adiciona documentação específica para os endpoints no Swagger
    fun create(@RequestBody request: CriarOrcamentoRequest): ResponseEntity<OrcamentoResponse> {
        val orcamento = service.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(orcamento)
    }

    @PutMapping
    fun update(@RequestBody orcamentoDentario: OrcamentoDentario): ResponseEntity<String> {
        val resultado = service.update(orcamentoDentario)
        return ResponseEntity.ok(resultado)
    }

    @GetMapping
    fun getAll(): ResponseEntity<List<OrcamentoResponse>> {
        return ResponseEntity.ok(service.getAll())
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<OrcamentoResponse> {
        return ResponseEntity.ok(service.getById(id))
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        service.delete(id)
        return ResponseEntity.noContent().build()
    }
}
