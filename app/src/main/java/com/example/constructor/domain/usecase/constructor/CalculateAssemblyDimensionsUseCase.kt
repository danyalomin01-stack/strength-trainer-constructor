package com.example.constructor.domain.usecase.constructor

import android.util.Log
import com.example.constructor.domain.model.Bounds3D
import com.example.constructor.domain.model.Dimensions

const val METERS_PER_SCENE_UNIT = 2.286f

class CalculateAssemblyDimensionsUseCase {
    operator fun invoke(bounds: Bounds3D, boundsState: Bounds3D?): Pair<Dimensions, Bounds3D>{
        val resultBounds: Bounds3D =
        if(boundsState == null) bounds
        else{
            Bounds3D(
                minX = minOf(bounds.minX, boundsState.minX),
                maxX = maxOf(bounds.maxX, boundsState.maxX),
                minY = minOf(bounds.minY, boundsState.minY),
                maxY = maxOf(bounds.maxY, boundsState.maxY),
                minZ = minOf(bounds.minZ, boundsState.minZ),
                maxZ = maxOf(bounds.maxZ, boundsState.maxZ),
            )
        }
        val dimensions = Dimensions(
            width = (resultBounds.maxX - resultBounds.minX) * METERS_PER_SCENE_UNIT,
            height = (resultBounds.maxY - resultBounds.minY) * METERS_PER_SCENE_UNIT,
            depth = (resultBounds.maxZ - resultBounds.minZ) * METERS_PER_SCENE_UNIT,
        )
        return dimensions to resultBounds

    }
}