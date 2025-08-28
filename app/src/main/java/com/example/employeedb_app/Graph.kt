package com.example.employeedb_app



import android.content.Context
import androidx.room.Room
import com.example.employeedb_app.data.EmployeeDatabase
import com.example.employeedb_app.data.EmployeeRepository

object Graph {

    lateinit var database: EmployeeDatabase

    val employeeRepository by lazy {
        EmployeeRepository(employeeDao = database.employeeDao())
    }

    fun provide(context: Context) {
        database = Room.databaseBuilder(
            context,
            EmployeeDatabase::class.java,
            "employeelist.db"
        ).build()
    }
}