package com.demo.legalcases.domain

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "cases")
class Case(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(unique = true, nullable = false)
    var caseNumber: String,

    @Column(nullable = false)
    var title: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: CaseStatus = CaseStatus.OPEN,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var caseType: CaseType,

    @Column(nullable = false)
    var openedDate: LocalDate = LocalDate.now(),

    var closedDate: LocalDate? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id")
    var client: Client? = null
)

enum class CaseStatus { OPEN, IN_PROGRESS, CLOSED, DISMISSED }
enum class CaseType { CRIMINAL, CIVIL, FAMILY, CORPORATE, EMPLOYMENT }
