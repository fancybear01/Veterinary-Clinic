package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository

class DeleteMedicalCardUseCase(
    private val repository: MedicalCardsRepository
) {
    suspend operator fun invoke(card: MedicalCard) {
        repository.deleteMedicalCard(card)
    }
}
