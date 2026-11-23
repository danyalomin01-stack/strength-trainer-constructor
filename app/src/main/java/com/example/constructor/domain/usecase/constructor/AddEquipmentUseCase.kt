package com.example.constructor.domain.usecase.constructor

import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.CategoryType
import com.example.constructor.domain.model.ConfiguredEquipment
import com.example.constructor.domain.model.Equipment
import com.example.constructor.domain.model.findConflict
import com.example.constructor.domain.repository.ConstructorRepository
import kotlinx.coroutines.flow.update


class AddEquipmentUseCase(
    private val repository: ConstructorRepository
) {
    operator fun invoke(equipment: Equipment, attachmentPoint: AttachmentPoint): Equipment? {
        val conflict = repository.getCurrentConfiguration().findConflict(equipment, attachmentPoint)
        if (conflict != null) return conflict
        repository.addEquipment(equipment, attachmentPoint)
        return null
    }
}