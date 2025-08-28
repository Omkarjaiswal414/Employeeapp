package com.example.employeedb_app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.employeedb_app.data.Employee
import com.example.employeedb_app.data.EmployeeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class EmployeeViewModel(
    private val employeeRepository: EmployeeRepository = Graph.employeeRepository
) : ViewModel() {

    // Form states
    var employeeIdState by mutableStateOf("")
    var firstNameState by mutableStateOf("")
    var lastNameState by mutableStateOf("")
    var emailState by mutableStateOf("")
    var phoneState by mutableStateOf("")
    var addressState by mutableStateOf("")
    var cityState by mutableStateOf("")
    var stateState by mutableStateOf("")
    var postalCodeState by mutableStateOf("")
    var departmentState by mutableStateOf("")
    var roleState by mutableStateOf("")
    var locationState by mutableStateOf("")
    var genderState by mutableStateOf("")
    var ageState by mutableStateOf("")
    var dateOfBirthState by mutableStateOf("")
    var dateOfJoiningState by mutableStateOf("")
    var salaryState by mutableStateOf("")
    var emergencyContactState by mutableStateOf("")

    lateinit var getAllEmployees: Flow<List<Employee>>

    init {
        viewModelScope.launch {
            getAllEmployees = employeeRepository.getEmployees()
        }
    }

    // State change functions with validation
    fun onEmployeeIdChanged(newValue: String) {
        // Only allow numeric input
        if (newValue.isEmpty() || newValue.all { it.isDigit() }) {
            employeeIdState = newValue
        }
    }

    fun onFirstNameChanged(newValue: String) {
        // Allow only alphabets and spaces
        if (newValue.all { it.isLetter() || it.isWhitespace() }) {
            firstNameState = newValue
        }
    }

    fun onLastNameChanged(newValue: String) {
        // Allow only alphabets and spaces
        if (newValue.all { it.isLetter() || it.isWhitespace() }) {
            lastNameState = newValue
        }
    }

    fun onEmailChanged(newValue: String) { emailState = newValue }

    fun onPhoneChanged(newValue: String) {
        // Only allow numeric input and limit to 10 digits
        if (newValue.length <= 10 && newValue.all { it.isDigit() }) {
            phoneState = newValue
        }
    }

    fun onAddressChanged(newValue: String) { addressState = newValue }

    fun onCityChanged(newValue: String) {
        // Allow only alphabets and spaces
        if (newValue.all { it.isLetter() || it.isWhitespace() }) {
            cityState = newValue
        }
    }

    fun onStateChanged(newValue: String) {
        // Allow only alphabets and spaces
        if (newValue.all { it.isLetter() || it.isWhitespace() }) {
            stateState = newValue
        }
    }

    fun onPostalCodeChanged(newValue: String) {
        // Only allow numeric input and limit to reasonable length
        if (newValue.length <= 10 && newValue.all { it.isDigit() }) {
            postalCodeState = newValue
        }
    }

    fun onDepartmentChanged(newValue: String) { departmentState = newValue }
    fun onRoleChanged(newValue: String) { roleState = newValue }
    fun onLocationChanged(newValue: String) { locationState = newValue }
    fun onGenderChanged(newValue: String) { genderState = newValue }

    fun onAgeChanged(newValue: String) {
        // Only allow numeric input and reasonable age range
        if (newValue.isEmpty() || (newValue.all { it.isDigit() } && (newValue.toIntOrNull() ?: 0) <= 120)) {
            ageState = newValue
        }
    }

    fun onDateOfBirthChanged(newValue: String) { dateOfBirthState = newValue }
    fun onDateOfJoiningChanged(newValue: String) { dateOfJoiningState = newValue }

    fun onSalaryChanged(newValue: String) {
        // Allow decimal numbers
        if (newValue.isEmpty() || isValidDecimal(newValue)) {
            salaryState = newValue
        }
    }

    fun onEmergencyContactChanged(newValue: String) {
        // Only allow numeric input and limit to 10 digits
        if (newValue.length <= 10 && newValue.all { it.isDigit() }) {
            emergencyContactState = newValue
        }
    }

    private fun isValidDecimal(value: String): Boolean {
        return try {
            value.toDouble()
            true
        } catch (e: NumberFormatException) {
            // Allow partial decimal input like "123."
            value.matches(Regex("^\\d*\\.?\\d*$"))
        }
    }

    fun addEmployee(employee: Employee) {
        viewModelScope.launch(Dispatchers.IO) {
            employeeRepository.addAnEmployee(employee)
        }
    }

    fun getAnEmployeeById(id: Long): Flow<Employee> {
        return employeeRepository.getAnEmployeeById(id)
    }

    fun updateEmployee(employee: Employee) {
        viewModelScope.launch(Dispatchers.IO) {
            employeeRepository.updateAnEmployee(employee)
        }
    }

    fun deleteEmployee(employee: Employee) {
        viewModelScope.launch(Dispatchers.IO) {
            employeeRepository.deleteAnEmployee(employee)
        }
    }

    fun clearFormStates() {
        employeeIdState = ""
        firstNameState = ""
        lastNameState = ""
        emailState = ""
        phoneState = ""
        addressState = ""
        cityState = ""
        stateState = ""
        postalCodeState = ""
        departmentState = ""
        roleState = ""
        locationState = ""
        genderState = ""
        ageState = ""
        dateOfBirthState = ""
        dateOfJoiningState = ""
        salaryState = ""
        emergencyContactState = ""
    }

    // Validation functions
    fun isValidEmail(): Boolean {
        return emailState.isNotEmpty() && android.util.Patterns.EMAIL_ADDRESS.matcher(emailState).matches()
    }

    fun isValidPhoneNumber(): Boolean {
        return phoneState.length == 10
    }

    fun isValidEmergencyContact(): Boolean {
        return emergencyContactState.length == 10
    }

    fun isValidSalary(): Boolean {
        val salary = salaryState.toDoubleOrNull() ?: 0.0
        return salary >= 1.0
    }

    fun areRequiredFieldsFilled(): Boolean {
        return employeeIdState.isNotEmpty() &&
                firstNameState.isNotEmpty() &&
                lastNameState.isNotEmpty() &&
                emailState.isNotEmpty() &&
                phoneState.isNotEmpty() &&
                addressState.isNotEmpty() &&
                cityState.isNotEmpty() &&
                stateState.isNotEmpty() &&
                postalCodeState.isNotEmpty() &&
                departmentState.isNotEmpty() &&
                roleState.isNotEmpty() &&
                locationState.isNotEmpty() &&
                genderState.isNotEmpty() &&
                dateOfBirthState.isNotEmpty() &&
                dateOfJoiningState.isNotEmpty() &&
                salaryState.isNotEmpty() &&
                emergencyContactState.isNotEmpty()
    }
}