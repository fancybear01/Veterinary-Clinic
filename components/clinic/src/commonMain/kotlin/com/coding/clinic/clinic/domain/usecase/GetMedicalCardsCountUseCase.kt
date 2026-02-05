package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository

class GetMedicalCardsCountUseCase(
    private val repository: MedicalCardsRepository
) {
    suspend operator fun invoke(): Long = repository.countMedicalCards()
}
