package com.example.employeedb_app

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.employeedb_app.data.Employee
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.abs

@Composable
fun AddEditEmployeeView(
    id: Long,
    viewModel: EmployeeViewModel,
    navController: NavController
) {
    val snackMessage = remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()
    val scaffoldState = rememberScaffoldState()
    val context = LocalContext.current

    // Load employee data if editing
    if (id != 0L) {
        val employee = viewModel.getAnEmployeeById(id).collectAsState(initial = Employee())
        LaunchedEffect(employee.value) {
            if (employee.value.id != 0L) {
                viewModel.employeeIdState = employee.value.employeeId.toString()
                viewModel.firstNameState = employee.value.firstName
                viewModel.lastNameState = employee.value.lastName
                viewModel.emailState = employee.value.email
                viewModel.phoneState = employee.value.phone
                viewModel.addressState = employee.value.address
                viewModel.cityState = employee.value.city
                viewModel.stateState = employee.value.state
                viewModel.postalCodeState = employee.value.postalCode
                viewModel.departmentState = employee.value.department
                viewModel.roleState = employee.value.role
                viewModel.locationState = employee.value.location
                viewModel.genderState = employee.value.gender
                viewModel.ageState = employee.value.age.toString()
                viewModel.dateOfBirthState = employee.value.dateOfBirth
                viewModel.dateOfJoiningState = employee.value.dateOfJoining
                viewModel.salaryState = employee.value.salary.toString()
                viewModel.emergencyContactState = employee.value.emergencyContact
            }
        }
    } else {
        LaunchedEffect(Unit) {
            viewModel.clearFormStates()
        }
    }

    // Date picker for DOB
    val dobDatePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
            viewModel.onDateOfBirthChanged(selectedDate)
            // Calculate age automatically
            val calendar = Calendar.getInstance()
            val currentYear = calendar.get(Calendar.YEAR)
            val currentMonth = calendar.get(Calendar.MONTH) + 1
            val currentDay = calendar.get(Calendar.DAY_OF_MONTH)

            var age = currentYear - year
            if (currentMonth < (month + 1) || (currentMonth == (month + 1) && currentDay < dayOfMonth)) {
                age--
            }
            viewModel.onAgeChanged(age.toString())
        },
        Calendar.getInstance().get(Calendar.YEAR),
        Calendar.getInstance().get(Calendar.MONTH),
        Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
    )

    // Date picker for Date of Joining
    val dojDatePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val selectedDate = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
            viewModel.onDateOfJoiningChanged(selectedDate)
        },
        Calendar.getInstance().get(Calendar.YEAR),
        Calendar.getInstance().get(Calendar.MONTH),
        Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
    )

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            AppBarView(
                title = if (id != 0L) "Edit Employee" else "Add Employee",
                onBackNavClicked = { navController.navigateUp() }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Employee ID
            EmployeeTextField(
                label = "Employee ID *",
                value = viewModel.employeeIdState,
                onValueChanged = { viewModel.onEmployeeIdChanged(it) },
                keyboardType = KeyboardType.Number,
                isError = viewModel.employeeIdState.isNotEmpty() && viewModel.employeeIdState.toIntOrNull() == null
            )
            Spacer(modifier = Modifier.height(8.dp))

            // First Name
            EmployeeTextField(
                label = "First Name *",
                value = viewModel.firstNameState,
                onValueChanged = { viewModel.onFirstNameChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Last Name
            EmployeeTextField(
                label = "Last Name *",
                value = viewModel.lastNameState,
                onValueChanged = { viewModel.onLastNameChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Email
            EmployeeTextField(
                label = "Email *",
                value = viewModel.emailState,
                onValueChanged = { viewModel.onEmailChanged(it) },
                keyboardType = KeyboardType.Email,
                isError = viewModel.emailState.isNotEmpty() && !isValidEmail(viewModel.emailState)
            )
            if (viewModel.emailState.isNotEmpty() && !isValidEmail(viewModel.emailState)) {
                Text(
                    text = "Please enter a valid email address",
                    color = Color.Red,
                    style = MaterialTheme.typography.caption,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Phone
            EmployeeTextField(
                label = "Phone Number * (10 digits)",
                value = viewModel.phoneState,
                onValueChanged = {
                    if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                        viewModel.onPhoneChanged(it)
                    }
                },
                keyboardType = KeyboardType.Number,
                isError = viewModel.phoneState.isNotEmpty() && viewModel.phoneState.length != 10
            )
            if (viewModel.phoneState.isNotEmpty() && viewModel.phoneState.length != 10) {
                Text(
                    text = "Phone number must be exactly 10 digits",
                    color = Color.Red,
                    style = MaterialTheme.typography.caption,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Address
            EmployeeTextField(
                label = "Address *",
                value = viewModel.addressState,
                onValueChanged = { viewModel.onAddressChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // City
            EmployeeTextField(
                label = "City *",
                value = viewModel.cityState,
                onValueChanged = { viewModel.onCityChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // State
            EmployeeTextField(
                label = "State *",
                value = viewModel.stateState,
                onValueChanged = { viewModel.onStateChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Postal Code
            EmployeeTextField(
                label = "Postal Code *",
                value = viewModel.postalCodeState,
                onValueChanged = { viewModel.onPostalCodeChanged(it) },
                keyboardType = KeyboardType.Number
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Department TextField
            EmployeeTextField(
                label = "Department *",
                value = viewModel.departmentState,
                onValueChanged = { viewModel.onDepartmentChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Role TextField
            EmployeeTextField(
                label = "Role *",
                value = viewModel.roleState,
                onValueChanged = { viewModel.onRoleChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Location TextField
            EmployeeTextField(
                label = "Location *",
                value = viewModel.locationState,
                onValueChanged = { viewModel.onLocationChanged(it) }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Gender Radio Buttons
            Text(
                text = "Gender *",
                style = MaterialTheme.typography.body1,
                color = Color.Black,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 4.dp)
            )

            val genderOptions = listOf("Male", "Female", "Other", "Prefer not to say")
            genderOptions.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.onGenderChanged(option) }
                        .padding(vertical = 4.dp)
                ) {
                    RadioButton(
                        selected = viewModel.genderState == option,
                        onClick = { viewModel.onGenderChanged(option) },
                        colors = RadioButtonDefaults.colors(
                            selectedColor = Color(0xFF2196F3),
                            unselectedColor = Color.Gray
                        )
                    )
                    Text(
                        text = option,
                        modifier = Modifier.padding(start = 8.dp),
                        color = Color.Black,
                        style = MaterialTheme.typography.body1
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Date of Birth with Date Picker
            OutlinedTextField(
                value = viewModel.dateOfBirthState,
                onValueChange = { },
                label = { Text(text = "Date of Birth * (DD/MM/YYYY)", color = Color.Black) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { dobDatePickerDialog.show() },
                enabled = false,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    disabledTextColor = Color.Black,
                    disabledBorderColor = Color.Gray,
                    disabledLabelColor = Color.Gray
                ),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Select Date",
                        tint = Color.Gray,
                        modifier = Modifier.clickable { dobDatePickerDialog.show() }
                    )
                }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Age (Auto-calculated, read-only)
            EmployeeTextField(
                label = "Age (Auto-calculated)",
                value = viewModel.ageState,
                onValueChanged = { },
                enabled = false
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Date of Joining with Date Picker
            OutlinedTextField(
                value = viewModel.dateOfJoiningState,
                onValueChange = { },
                label = { Text(text = "Date of Joining * (DD/MM/YYYY)", color = Color.Black) },
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { dojDatePickerDialog.show() },
                enabled = false,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    disabledTextColor = Color.Black,
                    disabledBorderColor = Color.Gray,
                    disabledLabelColor = Color.Gray
                ),
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Select Date",
                        tint = Color.Gray,
                        modifier = Modifier.clickable { dojDatePickerDialog.show() }
                    )
                }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Salary
            EmployeeTextField(
                label = "Salary *",
                value = viewModel.salaryState,
                onValueChanged = { viewModel.onSalaryChanged(it) },
                keyboardType = KeyboardType.Number,
                isError = viewModel.salaryState.isNotEmpty() && (viewModel.salaryState.toDoubleOrNull() ?: 0.0) < 1.0
            )
            if (viewModel.salaryState.isNotEmpty() && (viewModel.salaryState.toDoubleOrNull() ?: 0.0) < 1.0) {
                Text(
                    text = "Salary must be at least 1 INR",
                    color = Color.Red,
                    style = MaterialTheme.typography.caption,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Emergency Contact
            EmployeeTextField(
                label = "Emergency Contact * (10 digits)",
                value = viewModel.emergencyContactState,
                onValueChanged = {
                    if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                        viewModel.onEmergencyContactChanged(it)
                    }
                },
                keyboardType = KeyboardType.Number,
                isError = viewModel.emergencyContactState.isNotEmpty() && viewModel.emergencyContactState.length != 10
            )
            if (viewModel.emergencyContactState.isNotEmpty() && viewModel.emergencyContactState.length != 10) {
                Text(
                    text = "Emergency contact must be exactly 10 digits",
                    color = Color.Red,
                    style = MaterialTheme.typography.caption,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(24.dp))

            // Submit Button
            Button(
                onClick = {
                    val validationErrors = validateFormWithDetails(viewModel)
                    if (validationErrors.isEmpty()) {
                        val employee = if (id != 0L) {
                            Employee(
                                id = id,
                                employeeId = viewModel.employeeIdState.toIntOrNull() ?: 0,
                                firstName = viewModel.firstNameState.trim(),
                                lastName = viewModel.lastNameState.trim(),
                                email = viewModel.emailState.trim(),
                                phone = viewModel.phoneState.trim(),
                                address = viewModel.addressState.trim(),
                                city = viewModel.cityState.trim(),
                                state = viewModel.stateState.trim(),
                                postalCode = viewModel.postalCodeState.trim(),
                                department = viewModel.departmentState.trim(),
                                role = viewModel.roleState.trim(),
                                location = viewModel.locationState.trim(),
                                gender = viewModel.genderState.trim(),
                                age = viewModel.ageState.toIntOrNull() ?: 0,
                                dateOfBirth = viewModel.dateOfBirthState.trim(),
                                dateOfJoining = viewModel.dateOfJoiningState.trim(),
                                salary = viewModel.salaryState.toDoubleOrNull() ?: 0.0,
                                emergencyContact = viewModel.emergencyContactState.trim()
                            )
                        } else {
                            Employee(
                                employeeId = viewModel.employeeIdState.toIntOrNull() ?: 0,
                                firstName = viewModel.firstNameState.trim(),
                                lastName = viewModel.lastNameState.trim(),
                                email = viewModel.emailState.trim(),
                                phone = viewModel.phoneState.trim(),
                                address = viewModel.addressState.trim(),
                                city = viewModel.cityState.trim(),
                                state = viewModel.stateState.trim(),
                                postalCode = viewModel.postalCodeState.trim(),
                                department = viewModel.departmentState.trim(),
                                role = viewModel.roleState.trim(),
                                location = viewModel.locationState.trim(),
                                gender = viewModel.genderState.trim(),
                                age = viewModel.ageState.toIntOrNull() ?: 0,
                                dateOfBirth = viewModel.dateOfBirthState.trim(),
                                dateOfJoining = viewModel.dateOfJoiningState.trim(),
                                salary = viewModel.salaryState.toDoubleOrNull() ?: 0.0,
                                emergencyContact = viewModel.emergencyContactState.trim()
                            )
                        }

                        if (id != 0L) {
                            viewModel.updateEmployee(employee)
                            snackMessage.value = "Employee updated successfully"
                        } else {
                            viewModel.addEmployee(employee)
                            snackMessage.value = "Employee registered successfully"
                        }

                        scope.launch {
                            scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                            navController.navigateUp()
                        }
                    } else {
                        snackMessage.value = validationErrors.first()
                        scope.launch {
                            scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF2196F3))
            ) {
                Text(
                    text = if (id != 0L) "Update Employee" else "Register Employee",
                    color = Color.White,
                    style = TextStyle(fontSize = 18.sp)
                )
            }
        }
    }
}

@Composable
fun EmployeeTextField(
    label: String,
    value: String,
    onValueChanged: (String) -> Unit,
    keyboardType: KeyboardType = KeyboardType.Text,
    enabled: Boolean = true,
    isError: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChanged,
        label = { Text(text = label, color = Color.Black) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        enabled = enabled,
        isError = isError,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            textColor = Color.Black,
            focusedBorderColor = if (isError) Color.Red else Color(0xFF2196F3),
            unfocusedBorderColor = if (isError) Color.Red else Color.Gray,
            cursorColor = Color(0xFF2196F3),
            focusedLabelColor = if (isError) Color.Red else Color(0xFF2196F3),
            unfocusedLabelColor = if (isError) Color.Red else Color.Gray,
            disabledTextColor = Color.Black,
            disabledBorderColor = Color.Gray,
            disabledLabelColor = Color.Gray
        )
    )
}

private fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

private fun validateFormWithDetails(viewModel: EmployeeViewModel): List<String> {
    val errors = mutableListOf<String>()

    if (viewModel.employeeIdState.isEmpty()) {
        errors.add("Employee ID is required")
    } else if (viewModel.employeeIdState.toIntOrNull() == null) {
        errors.add("Employee ID must be a valid number")
    }

    if (viewModel.firstNameState.isEmpty()) {
        errors.add("First Name is required")
    }

    if (viewModel.lastNameState.isEmpty()) {
        errors.add("Last Name is required")
    }

    if (viewModel.emailState.isEmpty()) {
        errors.add("Email is required")
    } else if (!isValidEmail(viewModel.emailState)) {
        errors.add("Please enter a valid email address")
    }

    if (viewModel.phoneState.isEmpty()) {
        errors.add("Phone number is required")
    } else if (viewModel.phoneState.length != 10) {
        errors.add("Phone number must be exactly 10 digits")
    }

    if (viewModel.addressState.isEmpty()) {
        errors.add("Address is required")
    }

    if (viewModel.cityState.isEmpty()) {
        errors.add("City is required")
    }

    if (viewModel.stateState.isEmpty()) {
        errors.add("State is required")
    }

    if (viewModel.postalCodeState.isEmpty()) {
        errors.add("Postal Code is required")
    }

    if (viewModel.departmentState.isEmpty()) {
        errors.add("Department is required")
    }

    if (viewModel.roleState.isEmpty()) {
        errors.add("Role is required")
    }

    if (viewModel.locationState.isEmpty()) {
        errors.add("Location is required")
    }

    if (viewModel.genderState.isEmpty()) {
        errors.add("Gender is required")
    }

    if (viewModel.dateOfBirthState.isEmpty()) {
        errors.add("Date of Birth is required")
    }

    if (viewModel.dateOfJoiningState.isEmpty()) {
        errors.add("Date of Joining is required")
    }

    if (viewModel.salaryState.isEmpty()) {
        errors.add("Salary is required")
    } else if ((viewModel.salaryState.toDoubleOrNull() ?: 0.0) < 1.0) {
        errors.add("Salary must be at least 1 INR")
    }

    if (viewModel.emergencyContactState.isEmpty()) {
        errors.add("Emergency Contact is required")
    } else if (viewModel.emergencyContactState.length != 10) {
        errors.add("Emergency contact must be exactly 10 digits")
    }

    return errors
}