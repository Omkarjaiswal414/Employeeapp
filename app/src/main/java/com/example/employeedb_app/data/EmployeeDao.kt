package com.example.employeedb_app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class EmployeeDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun addEmployee(employeeEntity: Employee)

    @Query("SELECT * FROM `employee-table` ORDER BY id DESC")
    abstract fun getAllEmployees(): Flow<List<Employee>>

    @Query("SELECT * FROM `employee-table` WHERE id = :id")
    abstract fun getEmployeeById(id: Long): Flow<Employee>

    @Update
    abstract suspend fun updateEmployee(employeeEntity: Employee)

    @Delete
    abstract suspend fun deleteEmployee(employeeEntity: Employee)

    @Query("DELETE FROM `employee-table`")
    abstract suspend fun deleteAllEmployees()
}