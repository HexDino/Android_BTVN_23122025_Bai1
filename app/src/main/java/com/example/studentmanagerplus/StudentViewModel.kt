package com.example.studentmanagerplus

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.studentmanagerplus.database.StudentDao

class StudentViewModel(application: Application) : AndroidViewModel(application) {
    
    private val studentDao = StudentDao(application)
    
    // Danh sách sinh viên
    private val _students = MutableLiveData<MutableList<Student>>(mutableListOf())
    val students: LiveData<MutableList<Student>> = _students
    
    // Sinh viên đang được chọn để cập nhật
    private val _selectedStudent = MutableLiveData<Student?>()
    val selectedStudent: LiveData<Student?> = _selectedStudent
    
    init {
        // Load dữ liệu từ database
        loadStudentsFromDatabase()
    }
    
    private fun loadStudentsFromDatabase() {
        val studentList = studentDao.getAllStudents().toMutableList()
        
        // Nếu database rỗng, thêm dữ liệu mẫu
        if (studentList.isEmpty()) {
            addSampleData()
        } else {
            _students.value = studentList
        }
    }
    
    private fun addSampleData() {
        val sampleStudents = listOf(
            Student("20200001", "Nguyễn Văn A", "0901234567", "Hà Nội"),
            Student("20200002", "Trần Thị B", "0902345678", "Hồ Chí Minh"),
            Student("20200003", "Lê Văn C", "0903456789", "Đà Nẵng"),
            Student("20200004", "Phạm Thị D", "0904567890", "Hải Phòng"),
            Student("20200005", "Hoàng Văn E", "0905678901", "Cần Thơ")
        )
        
        // Lưu dữ liệu mẫu vào database
        sampleStudents.forEach { student ->
            studentDao.insert(student)
        }
        
        // Reload từ database
        loadStudentsFromDatabase()
    }
    
    // Thêm sinh viên mới
    fun addStudent(student: Student) {
        // Lưu vào database
        val result = studentDao.insert(student)
        
        if (result != -1L) {
            // Cập nhật UI
            val currentList = _students.value ?: mutableListOf()
            currentList.add(student)
            _students.value = currentList
        }
    }
    
    // Cập nhật sinh viên
    fun updateStudent(student: Student) {
        // Cập nhật trong database
        val result = studentDao.update(student)
        
        if (result > 0) {
            // Cập nhật UI
            val currentList = _students.value ?: mutableListOf()
            val index = currentList.indexOfFirst { it.id == student.id }
            if (index != -1) {
                currentList[index] = student
                _students.value = currentList
            }
        }
    }
    
    // Xóa sinh viên
    fun deleteStudent(studentId: String) {
        // Xóa khỏi database
        val result = studentDao.delete(studentId)
        
        if (result > 0) {
            // Cập nhật UI
            val currentList = _students.value ?: mutableListOf()
            currentList.removeIf { it.id == studentId }
            _students.value = currentList
        }
    }
    
    // Chọn sinh viên để cập nhật
    fun selectStudent(student: Student) {
        _selectedStudent.value = student
    }
    
    // Xóa sinh viên đã chọn
    fun clearSelectedStudent() {
        _selectedStudent.value = null
    }
    
    // Kiểm tra MSSV đã tồn tại chưa
    fun isStudentIdExists(id: String): Boolean {
        return studentDao.isStudentIdExists(id)
    }
}

