package com.example.constructor.domain.model

import kotlin.math.abs

private const val EPS = 0.01f

private fun EquipmentPosition.samePlace(o: EquipmentPosition) =
    abs(x - o.x) < EPS && abs(y - o.y) < EPS && abs(z - o.z) < EPS

private fun Zone.overlaps(o: Zone, margin: Float = 0.02f) =
    face == o.face && yMin < o.yMax + margin && o.yMin < yMax + margin

fun ConstructorConfiguration.findConflict(equipment: Equipment, point: AttachmentPoint): Equipment? =
    this.equipment.firstOrNull { placed ->
        val other = placed.equipment
        if (other.id == equipment.id || other.category == CategoryType.POWER_RACK) false
        else {
            val a = placed.attachmentPoint.zone
            val b = point.zone
            if (a != null && b != null) a.overlaps(b)
            else placed.attachmentPoint.position.samePlace(point.position)
        }
    }?.equipment