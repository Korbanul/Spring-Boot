package com.StudentManagement.StudentManagement.Service.impl;

import com.StudentManagement.StudentManagement.Dto.NewStudentDto;
import com.StudentManagement.StudentManagement.Dto.StudentDto;
import com.StudentManagement.StudentManagement.Entity.Student;
import com.StudentManagement.StudentManagement.Respository.StudentRepository;
import com.StudentManagement.StudentManagement.Service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceimpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelmapper;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudent() {
        List<Student> students=studentRepository.findAll();
        // need to return StudentDto object list
        //using variable return         List<StudentDto> studentDtos=students.stream().map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
        //here using inline way without creating a variable
        return students.stream().map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student Not Found With The Id: "+id));
        return modelmapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto crateNewStudent(NewStudentDto newStudentDto) {
        Student student1=modelmapper.map(newStudentDto,Student.class);
        Student student=studentRepository.save(student1);
        return modelmapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("No Student Found With Id: "+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudet(Long id, NewStudentDto newStudentDto) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Stusent Not Found With Id: "+id));
        modelmapper.map(newStudentDto,student);
          student=studentRepository.save(student);
        return modelmapper.map(student,StudentDto.class);
    }

    @Override
    public NewStudentDto paritialUpdateStudent(Long id, Map<String, Object> update) {
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Stusent Not Found With Id: "+id));
        update.forEach((field,value)->{
            switch (field) {
                case "name":student.setName((String) value);
                break;
                case "email":student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("Field is Not Supported");

            }
        });
          Student updatedstudent=studentRepository.save(student); //We are updating value inside lamda so need to be final
        return modelMapper.map(updatedstudent, NewStudentDto.class);
    }



}
