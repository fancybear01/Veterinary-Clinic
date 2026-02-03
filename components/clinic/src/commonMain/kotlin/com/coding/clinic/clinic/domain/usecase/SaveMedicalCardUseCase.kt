package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository

class SaveMedicalCardUseCase(
    private val repository: MedicalCardsRepository
) {
    suspend operator fun invoke(card: MedicalCard) {
        repository.saveMedicalCard(card)
    }
}
