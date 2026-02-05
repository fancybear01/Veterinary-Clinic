@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.coding.clinic_home_screen_impl.screen.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeAction
import com.coding.clinic_home_screen_impl.screen.mvi.ClinicHomeState

@Composable
internal fun PatientsTab(
    state: ClinicHomeState,
    onAction: (ClinicHomeAction) -> Unit
) {
    val form = state.patientForm
    val query = state.patientQuery
    val filteredPatients = state.patients.filter { patient ->
        if (query.isBlank()) return@filter true
        val needle = query.trim().lowercase()
        patient.name.lowercase().contains(needle) ||
            patient.species.lowercase().contains(needle) ||
            patient.ownerName.lowercase().contains(needle) ||
            patient.id.contains(needle)
    }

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
                    leadingIcon = { Icon(Icons.Default.Face, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.species,
                    onValueChange = { onAction(ClinicHomeAction.PatientSpeciesChanged(it)) },
                    label = { Text("Вид") },
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.ownerName,
                    onValueChange = { onAction(ClinicHomeAction.PatientOwnerNameChanged(it)) },
                    label = { Text("Владелец") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.ownerPhone,
                    onValueChange = { onAction(ClinicHomeAction.PatientOwnerPhoneChanged(it)) },
                    label = { Text("Телефон владельца") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.notes,
                    onValueChange = { onAction(ClinicHomeAction.PatientNotesChanged(it)) },
                    label = { Text("Примечания") },
                    leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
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
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { onAction(ClinicHomeAction.PatientQueryChanged(it)) },
                label = { Text("Поиск пациента") },
                placeholder = { Text("Кличка, вид, владелец или ID") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = if (query.isNotEmpty()) {
                    {
                        IconButton(onClick = { onAction(ClinicHomeAction.PatientQueryChanged("")) }) {
                            Icon(Icons.Default.Clear, contentDescription = "Очистить")
                        }
                    }
                } else null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                singleLine = true
            )
        }
        if (state.patients.isEmpty()) {
            item { EmptyState(text = "Пока нет пациентов") }
        } else if (filteredPatients.isEmpty()) {
            item { EmptyState(text = "Ничего не найдено") }
        }
        items(filteredPatients, key = { it.id }) { patient ->
            ListCard(
                title = patient.name,
                details = buildMap {
                    put("ID", patient.id)
                    put("Вид", patient.species)
                    if (patient.ownerName.isNotBlank()) {
                        put("Владелец", patient.ownerName)
                    }
                    if (patient.ownerPhone.isNotBlank()) {
                        put("Телефон", patient.ownerPhone)
                    }
                    if (!patient.notes.isNullOrBlank()) {
                        put("Примечание", patient.notes ?: "")
                    }
                },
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
    var patientsExpanded by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(text = "Новая запись")
            FormCard {
                ErrorMessage(state.errorMessage)
                ExposedDropdownMenuBox(
                    expanded = patientsExpanded,
                    onExpandedChange = { patientsExpanded = it }
                ) {
                    OutlinedTextField(
                        value = form.patientId,
                        onValueChange = { onAction(ClinicHomeAction.AppointmentPatientIdChanged(it)) },
                        label = { Text("Пациент (ID)") },
                        placeholder = { Text("Выберите пациента") },
                        supportingText = { Text("ID указан в списке пациентов") },
                        leadingIcon = { Icon(Icons.Default.Face, contentDescription = null) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable, true),
                        singleLine = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = patientsExpanded) },
                        readOnly = true
                    )
                    ExposedDropdownMenu(
                        expanded = patientsExpanded,
                        onDismissRequest = { patientsExpanded = false }
                    ) {
                        state.patients.forEach { patient ->
                            DropdownMenuItem(
                                text = { Text("${patient.name} • ${patient.id}") },
                                onClick = {
                                    onAction(ClinicHomeAction.AppointmentPatientIdChanged(patient.id))
                                    patientsExpanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = form.doctorName,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentDoctorNameChanged(it)) },
                    label = { Text("Врач") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.visitTime,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentVisitTimeChanged(it)) },
                    label = { Text("Дата/время") },
                    placeholder = { Text("Напр.: 12.02 14:30") },
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.reason,
                    onValueChange = { onAction(ClinicHomeAction.AppointmentReasonChanged(it)) },
                    label = { Text("Причина") },
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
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
        if (state.appointments.isEmpty()) {
            item { EmptyState(text = "Пока нет записей") }
        }
        items(state.appointments, key = { it.id }) { appointment ->
            ListCard(
                title = appointment.doctorName,
                details = mapOf(
                    "Дата" to appointment.visitTime,
                    "Пациент (ID)" to appointment.patientId
                ),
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
    var patientsExpanded by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionTitle(text = "Новая медкарта")
            FormCard {
                ErrorMessage(state.errorMessage)
                ExposedDropdownMenuBox(
                    expanded = patientsExpanded,
                    onExpandedChange = { patientsExpanded = it }
                ) {
                    OutlinedTextField(
                        value = form.patientId,
                        onValueChange = { onAction(ClinicHomeAction.MedicalCardPatientIdChanged(it)) },
                        label = { Text("Пациент (ID)") },
                        placeholder = { Text("Выберите пациента") },
                        supportingText = { Text("ID указан в списке пациентов") },
                        leadingIcon = { Icon(Icons.Default.Face, contentDescription = null) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable, true),
                        singleLine = true,
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = patientsExpanded) }
                    )
                    ExposedDropdownMenu(
                        expanded = patientsExpanded,
                        onDismissRequest = { patientsExpanded = false }
                    ) {
                        state.patients.forEach { patient ->
                            DropdownMenuItem(
                                text = { Text("${patient.name} • ${patient.id}") },
                                onClick = {
                                    onAction(ClinicHomeAction.MedicalCardPatientIdChanged(patient.id))
                                    patientsExpanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = form.diagnosis,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardDiagnosisChanged(it)) },
                    label = { Text("Диагноз") },
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.treatment,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardTreatmentChanged(it)) },
                    label = { Text("Лечение") },
                    leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.visitTime,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardVisitTimeChanged(it)) },
                    label = { Text("Дата/время") },
                    placeholder = { Text("Напр.: 12.02 14:30") },
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )
                OutlinedTextField(
                    value = form.notes,
                    onValueChange = { onAction(ClinicHomeAction.MedicalCardNotesChanged(it)) },
                    label = { Text("Примечания") },
                    leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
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
        if (state.medicalCards.isEmpty()) {
            item { EmptyState(text = "Пока нет медкарт") }
        }
        items(state.medicalCards, key = { it.id }) { card ->
            val patientName = state.patients.find { it.id == card.patientId }?.name ?: "Неизвестный"
            ListCard(
                title = card.diagnosis,
                details = buildMap {
                    put("Пациент", "$patientName")
                    if (card.visitTime.isNotBlank()) {
                        put("Дата", card.visitTime)
                    }
                    if (card.treatment.isNotBlank()) {
                        put("Лечение", card.treatment)
                    }
                    if (!card.notes.isNullOrBlank()) {
                        put("Примечание", card.notes ?: "")
                    }
                },
                onEdit = { onAction(ClinicHomeAction.MedicalCardEditClicked(card)) },
                onDelete = { onAction(ClinicHomeAction.MedicalCardDeleteClicked(card)) }
            )
        }
    }
}

@Composable
internal fun EmptyState(text: String) {
    Text(
        text = text,
        style = androidx.compose.material3.MaterialTheme.typography.bodySmall,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
    )
}
