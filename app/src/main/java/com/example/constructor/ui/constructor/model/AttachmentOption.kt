package com.example.constructor.ui.constructor.model

import com.example.constructor.domain.model.AttachmentPoint

data class AttachmentOption(
    val attachmentPoint: AttachmentPoint = AttachmentPoint(),
    val selected: Boolean = false
)