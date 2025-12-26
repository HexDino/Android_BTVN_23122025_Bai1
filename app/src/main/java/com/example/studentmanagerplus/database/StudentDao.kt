package com.example.studentmanagerplus.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.studentmanagerplus.Student

class StudentDao(context: Context) {
    
    private val dbHelper = StudentDatabaseHelper(context)

    // Thêm sinh viên mới
    fun insert(student: Student): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(StudentDatabaseHelper.COLUMN_ID, student.id)
            put(StudentDatabaseHelper.COLUMN_NAME, student.name)
            put(StudentDatabaseHelper.COLUMN_PHONE, student.phone)
            put(StudentDatabaseHelper.COLUMN_ADDRESS, student.address)
        }
        
        val result = db.insert(StudentDatabaseHelper.TABLE_STUDENTS, null, values)
        db.close()
        return result
    }

    // Cập nhật sinh viên
    fun update(student: Student): Int {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(StudentDatabaseHelper.COLUMN_NAME, student.name)
            put(StudentDatabaseHelper.COLUMN_PHONE, student.phone)
            put(StudentDatabaseHelper.COLUMN_ADDRESS, student.address)
        }
        
        val result = db.update(
            StudentDatabaseHelper.TABLE_STUDENTS,
            values,
            "${StudentDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(student.id)
        )
        db.close()
        return result
    }

    // Xóa sinh viên
    fun delete(studentId: String): Int {
        val db = dbHelper.writableDatabase
        val result = db.delete(
            StudentDatabaseHelper.TABLE_STUDENTS,
            "${StudentDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(studentId)
        )
        db.close()
        return result
    }

    // Lấy tất cả sinh viên
    fun getAllStudents(): List<Student> {
        val students = mutableListOf<Student>()
        val db = dbHelper.readableDatabase
        
        val cursor: Cursor = db.query(
            StudentDatabaseHelper.TABLE_STUDENTS,
            null,
            null,
            null,
            null,
            null,
            StudentDatabaseHelper.COLUMN_ID
        )
        
        with(cursor) {
            while (moveToNext()) {
                val id = getString(getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_ID))
                val name = getString(getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_NAME))
                val phone = getString(getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_PHONE))
                val address = getString(getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_ADDRESS))
                
                students.add(Student(id, name, phone, address))
            }
        }
        cursor.close()
        db.close()
        
        return students
    }

    // Kiểm tra MSSV đã tồn tại
    fun isStudentIdExists(studentId: String): Boolean {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            StudentDatabaseHelper.TABLE_STUDENTS,
            arrayOf(StudentDatabaseHelper.COLUMN_ID),
            "${StudentDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(studentId),
            null,
            null,
            null
        )
        
        val exists = cursor.count > 0
        cursor.close()
        db.close()
        
        return exists
    }

    // Lấy sinh viên theo ID
    fun getStudentById(studentId: String): Student? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            StudentDatabaseHelper.TABLE_STUDENTS,
            null,
            "${StudentDatabaseHelper.COLUMN_ID} = ?",
            arrayOf(studentId),
            null,
            null,
            null
        )
        
        var student: Student? = null
        if (cursor.moveToFirst()) {
            val id = cursor.getString(cursor.getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_ID))
            val name = cursor.getString(cursor.getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_NAME))
            val phone = cursor.getString(cursor.getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_PHONE))
            val address = cursor.getString(cursor.getColumnIndexOrThrow(StudentDatabaseHelper.COLUMN_ADDRESS))
            
            student = Student(id, name, phone, address)
        }
        
        cursor.close()
        db.close()
        
        return student
    }
}
