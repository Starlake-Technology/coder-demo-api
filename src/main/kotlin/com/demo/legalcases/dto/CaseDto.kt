package com.demo.legalcases.dto

import com.demo.legalcases.domain.CaseStatus
import com.demo.legalcases.domain.CaseType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.LocalDate

data class CaseRequest(
    @field:NotBlank val caseNumber: String,
    @field:NotBlank val title: String,
    val description: String? = null,
    @field:NotNull val caseType: CaseType,
    val clientId: Long? = null
)

data class CaseResponse(
    val id: Long,
    val caseNumber: String,
    val title: String,
    val description: String?,
    val status: CaseStatus,
    val caseType: CaseType,
    val openedDate: LocalDate,
    val closedDate: LocalDate?,
    val clientName: String?
)
