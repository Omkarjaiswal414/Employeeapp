package com.example.employeedb_app.data

import kotlinx.coroutines.flow.Flow

class EmployeeRepository(private val employeeDao: EmployeeDao) {

    suspend fun addAnEmployee(employee: Employee) {
        employeeDao.addEmployee(employee)
    }

    fun getEmployees(): Flow<List<Employee>> = employeeDao.getAllEmployees()

    fun getAnEmployeeById(id: Long): Flow<Employee> {
        return employeeDao.getEmployeeById(id)
    }

    suspend fun updateAnEmployee(employee: Employee) {
        employeeDao.updateEmployee(employee)
    }

    suspend fun deleteAnEmployee(employee: Employee) {
        employeeDao.deleteEmployee(employee)
    }

    suspend fun deleteAllEmployees() {
        employeeDao.deleteAllEmployees()
    }
}