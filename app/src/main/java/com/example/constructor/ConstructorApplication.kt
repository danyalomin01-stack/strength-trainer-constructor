package com.example.constructor

import android.app.Application
import com.example.constructor.data.di.AppContainer
import com.example.constructor.data.di.AppDataContainer

class ConstructorApplication: Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer()
    }
}