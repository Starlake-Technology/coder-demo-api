package com.demo.legalcases.dto

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class ClientRequest(
    @field:NotBlank val firstName: String,
    @field:NotBlank val lastName: String,
    @field:NotBlank @field:Email val email: String,
    val phone: String? = null,
    val address: String? = null
)

data class ClientResponse(
    val id: Long,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String?,
    val address: String?,
    val activeCaseCount: Int
)
