package com.example.employeedb_app.data


import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employee-table")
data class Employee(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    @ColumnInfo(name = "employee-id")
    val employeeId: Int = 0,

    @ColumnInfo(name = "first-name")
    val firstName: String = "",

    @ColumnInfo(name = "last-name")
    val lastName: String = "",

    @ColumnInfo(name = "email")
    val email: String = "",

    @ColumnInfo(name = "phone")
    val phone: String = "",

    @ColumnInfo(name = "address")
    val address: String = "",

    @ColumnInfo(name = "city")
    val city: String = "",

    @ColumnInfo(name = "state")
    val state: String = "",

    @ColumnInfo(name = "postal-code")
    val postalCode: String = "",

    @ColumnInfo(name = "department")
    val department: String = "",

    @ColumnInfo(name = "role")
    val role: String = "",

    @ColumnInfo(name = "location")
    val location: String = "",

    @ColumnInfo(name = "gender")
    val gender: String = "",

    @ColumnInfo(name = "age")
    val age: Int = 0,

    @ColumnInfo(name = "date-of-birth")
    val dateOfBirth: String = "",

    @ColumnInfo(name = "date-of-joining")
    val dateOfJoining: String = "",

    @ColumnInfo(name = "salary")
    val salary: Double = 0.0,

    @ColumnInfo(name = "emergency-contact")
    val emergencyContact: String = ""
)