package com.demo.legalcases.controller

import com.demo.legalcases.domain.CaseStatus
import com.demo.legalcases.domain.CaseType
import com.demo.legalcases.dto.CaseRequest
import com.demo.legalcases.dto.CaseResponse
import com.demo.legalcases.service.CaseService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/cases")
class CaseController(private val caseService: CaseService) {

    @GetMapping
    fun getAll(
        @RequestParam status: CaseStatus? = null,
        @RequestParam caseType: CaseType? = null
    ): List<CaseResponse> = caseService.getAll(status, caseType)

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): CaseResponse =
        caseService.getById(id)

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun create(@Valid @RequestBody request: CaseRequest): CaseResponse =
        caseService.create(request)

    @PatchMapping("/{id}/status")
    fun updateStatus(
        @PathVariable id: Long,
        @RequestParam status: CaseStatus
    ): CaseResponse = caseService.updateStatus(id, status)
}
