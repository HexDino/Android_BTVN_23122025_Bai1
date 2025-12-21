package com.example.studentmanagerplus

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class StudentViewModel : ViewModel() {
    
    // Danh sách sinh viên
    private val _students = MutableLiveData<MutableList<Student>>(mutableListOf())
    val students: LiveData<MutableList<Student>> = _students
    
    // Sinh viên đang được chọn để cập nhật
    private val _selectedStudent = MutableLiveData<Student?>()
    val selectedStudent: LiveData<Student?> = _selectedStudent
    
    init {
        // Thêm dữ liệu mẫu
        addSampleData()
    }
    
    private fun addSampleData() {
        val sampleStudents = mutableListOf(
            Student("20200001", "Nguyễn Văn A", "0901234567", "Hà Nội"),
            Student("20200002", "Trần Thị B", "0902345678", "Hồ Chí Minh"),
            Student("20200003", "Lê Văn C", "0903456789", "Đà Nẵng"),
            Student("20200004", "Phạm Thị D", "0904567890", "Hải Phòng"),
            Student("20200005", "Hoàng Văn E", "0905678901", "Cần Thơ")
        )
        _students.value = sampleStudents
    }
    
    // Thêm sinh viên mới
    fun addStudent(student: Student) {
        val currentList = _students.value ?: mutableListOf()
        currentList.add(student)
        _students.value = currentList
    }
    
    // Cập nhật sinh viên
    fun updateStudent(student: Student) {
        val currentList = _students.value ?: mutableListOf()
        val index = currentList.indexOfFirst { it.id == student.id }
        if (index != -1) {
            currentList[index] = student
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
        return _students.value?.any { it.id == id } ?: false
    }
}

