package com.StudentManagement.StudentManagement.Service;


import com.StudentManagement.StudentManagement.Dto.NewStudentDto;
import com.StudentManagement.StudentManagement.Dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudent();
    StudentDto getStudentById(Long id);

    StudentDto crateNewStudent(NewStudentDto newStudentDto);

    void deleteStudentById(Long id);

    StudentDto updateStudet(Long id, NewStudentDto newStudentDto);

    NewStudentDto paritialUpdateStudent(Long id, Map<String,Object> update);
}
