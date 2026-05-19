package com.demo.legalcases.repository

import com.demo.legalcases.domain.Case
import com.demo.legalcases.domain.CaseStatus
import com.demo.legalcases.domain.CaseType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CaseRepository : JpaRepository<Case, Long> {
    fun findByStatus(status: CaseStatus): List<Case>
    fun findByCaseType(caseType: CaseType): List<Case>
    fun findByClientId(clientId: Long): List<Case>
    fun existsByCaseNumber(caseNumber: String): Boolean
}
