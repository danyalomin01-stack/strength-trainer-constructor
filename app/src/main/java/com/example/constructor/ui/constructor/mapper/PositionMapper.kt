package com.example.constructor.ui.constructor.mapper

import com.example.constructor.domain.model.EquipmentPosition
import io.github.sceneview.math.Position

fun EquipmentPosition.toPosition(): Position {
    return Position(
        x = this.x,
        y = this.y,
        z = this.z
    )
}