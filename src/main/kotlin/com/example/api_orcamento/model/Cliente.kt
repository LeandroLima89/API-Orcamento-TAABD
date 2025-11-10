package com.example.api_orcamento.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity // Indica que essa classe é uma entidade. Será persistida no banco.
@Table(name = "Cliente") // Define o nome da tabela no banco
data class Cliente(
    //Atributos da tabela
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val nome: String,
    val endereco: String,
    val email: String
)