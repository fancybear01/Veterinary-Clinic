package com.coding.clinic_home_screen_impl.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeAction
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeState

@Composable
internal fun PatientsTab(
    state: ClinicHomeState,
    onAction: (ClinicHomeAction) -> Unit
) {
    val form = state.patientForm
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(text = "Новый пациент")
            FormCard {
                ErrorMessage(state.errorMessage)
                OutlinedTextField(
                    value = form.name,
                    onValueChange = { onAction(ClinicHomeAction.PatientNameChanged(it)) },
                    label = { Text("Кличка") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.species,
                    onValueChange = { onAction(ClinicHomeAction.PatientSpeciesChanged(it)) },
                    label = { Text("Вид") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.ownerName,
                    onValueChange = { onAction(ClinicHomeAction.PatientOwnerNameChanged(it)) },
                    label = { Text("Владелец") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.ownerPhone,
                    onValueChange = { onAction(ClinicHomeAction.PatientOwnerPhoneChanged(it)) },
                    label = { Text("Телефон владельца") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.notes,
                    onValueChange = { onAction(ClinicHomeAction.PatientNotesChanged(it)) },
                    label = { Text("Примечания") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Row {
                    Button(
                        onClick = { onAction(ClinicHomeAction.PatientSaveClicked) },
                        enabled = form.name.isNotBlank() && form.species.isNotBlank()
                    ) {
                        Text(if (form.editingId == null) "Сохранить" else "Обновить")
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { onAction(ClinicHomeAction.PatientClearClicked) }) {
                        Text("Очистить")
                    }
                }
            }
        }

        item { SectionTitle(text = "Список пациентов") }
        items(state.patients, key = { it.id }) { patient ->
            ListCard(
                title = patient.name,
                subtitle = "${patient.species} • ${patient.ownerName}",
                onEdit = { onAction(ClinicHomeAction.PatientEditClicked(patient)) },
                onDelete = { onAction(ClinicHomeAction.PatientDeleteClicked(patient)) }
            )
        }
    }
}

@Composable
internal fun AppointmentsTab(
    state: ClinicHomeState,
    onAction: (ClinicHomeAction) -> Unit
) {
    val form = state.appointmentForm
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(text = "Новая запись")
            FormCard {
                ErrorMessage(state.errorMessage)
                OutlinedTextField(
                    value = form.patientId,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentPatientIdChanged(it)) },
                    label = { Text("ID пациента") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.doctorName,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentDoctorNameChanged(it)) },
                    label = { Text("Врач") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.visitTime,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentVisitTimeChanged(it)) },
                    label = { Text("Дата/время") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.reason,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentReasonChanged(it)) },
                    label = { Text("Причина") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Row {
                    Button(
                        onClick = { onAction(ClinicHomeAction.AppointmentSaveClicked) },
                        enabled = form.patientId.isNotBlank() && form.doctorName.isNotBlank()
                    ) {
                        Text(if (form.editingId == null) "Сохранить" else "Обновить")
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { onAction(ClinicHomeAction.AppointmentClearClicked) }) {
                        Text("Очистить")
                    }
                }
            }
        }

        item { SectionTitle(text = "Список записей") }
        items(state.appointments, key = { it.id }) { appointment ->
            ListCard(
                title = appointment.doctorName,
                subtitle = "${appointment.visitTime} • ${appointment.patientId}",
                onEdit = { onAction(ClinicHomeAction.AppointmentEditClicked(appointment)) },
                onDelete = { onAction(ClinicHomeAction.AppointmentDeleteClicked(appointment)) }
            )
        }
    }
}

@Composable
internal fun MedicalCardsTab(
    state: ClinicHomeState,
    onAction: (ClinicHomeAction) -> Unit
) {
    val form = state.medicalCardForm
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(text = "Новая медкарта")
            FormCard {
                ErrorMessage(state.errorMessage)
                OutlinedTextField(
                    value = form.patientId,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardPatientIdChanged(it)) },
                    label = { Text("ID пациента") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.diagnosis,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardDiagnosisChanged(it)) },
                    label = { Text("Диагноз") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.treatment,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardTreatmentChanged(it)) },
                    label = { Text("Лечение") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.visitTime,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardVisitTimeChanged(it)) },
                    label = { Text("Дата/время") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = form.notes,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardNotesChanged(it)) },
                    label = { Text("Примечания") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Row {
                    Button(
                        onClick = { onAction(ClinicHomeAction.MedicalCardSaveClicked) },
                        enabled = form.patientId.isNotBlank() && form.diagnosis.isNotBlank()
                    ) {
                        Text(if (form.editingId == null) "Сохранить" else "Обновить")
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { onAction(ClinicHomeAction.MedicalCardClearClicked) }) {
                        Text("Очистить")
                    }
                }
            }
        }

        item { SectionTitle(text = "Список медкарт") }
        items(state.medicalCards, key = { it.id }) { card ->
            ListCard(
                title = card.diagnosis,
                subtitle = "${card.visitTime} • ${card.patientId}",
                onEdit = { onAction(ClinicHomeAction.MedicalCardEditClicked(card)) },
                onDelete = { onAction(ClinicHomeAction.MedicalCardDeleteClicked(card)) }
            )
        }
    }
}

@Composable
internal fun ErrorMessage(message: String?) {
    if (message.isNullOrBlank()) return
    Text(
        text = message,
        color = MaterialTheme.colorScheme.error,
        style = MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(bottom = 4.dp)
    )
}

@Composable
internal fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
internal fun FormCard(content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = Modifier.padding(horizontal = 16.dp)) {
        androidx.compose.foundation.layout.Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            content()
        }
    }
}

@Composable
internal fun ListCard(
    title: String,
    subtitle: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = Modifier.padding(horizontal = 16.dp)) {
        androidx.compose.foundation.layout.Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleSmall)
            Text(text = subtitle, style = MaterialTheme.typography.bodySmall)
            Spacer(Modifier.height(8.dp))
            Row {
                Button(onClick = onEdit) { Text("Редактировать") }
                Spacer(Modifier.width(8.dp))
                Button(onClick = onDelete) { Text("Удалить") }
            }
        }
    }
}
