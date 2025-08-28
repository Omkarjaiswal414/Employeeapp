package com.example.employeedb_app

import android.app.Application

class EmployeeListApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}