package com.example.constructor.ui.constructor.model

import androidx.annotation.DrawableRes
import com.example.constructor.domain.model.AttachmentPoint
import com.example.constructor.domain.model.Equipment

data class EquipmentItem(
    val equipment: Equipment = Equipment(),
    val selected: Boolean = false,
    @DrawableRes val image: Int = -1,
    val position: AttachmentPoint = AttachmentPoint(),
    val attachmentOptions: List<AttachmentOption> = emptyList()
)