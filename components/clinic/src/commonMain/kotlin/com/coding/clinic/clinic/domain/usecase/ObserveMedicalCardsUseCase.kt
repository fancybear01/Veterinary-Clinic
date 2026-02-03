package com.coding.clinic.clinic.domain.usecase

import com.coding.clinic.clinic.domain.model.MedicalCard
import com.coding.clinic.clinic.domain.repository.MedicalCardsRepository
import kotlinx.coroutines.flow.Flow

class ObserveMedicalCardsUseCase(
    private val repository: MedicalCardsRepository
) {
    operator fun invoke(): Flow<List<MedicalCard>> = repository.observeMedicalCards()
}
