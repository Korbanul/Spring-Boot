package com.StudentManagement.StudentManagement.Controller;

import com.StudentManagement.StudentManagement.Dto.NewStudentDto;
import com.StudentManagement.StudentManagement.Dto.StudentDto;
import com.StudentManagement.StudentManagement.Service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    //we can also use StudentService automatically studentServiceimpl beans will create

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent() {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent()); //1 way
        return ResponseEntity.ok(studentService.getAllStudent()); //2nd way
    }

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Public endpoint";
    }
    @GetMapping("/teacher")
    public String teacherEndpoint() {
        return "Teacher endpoint";
    }
    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Admin endpoint";
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok( studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> CreateNewStudent(@RequestBody @Valid NewStudentDto newStudentDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.crateNewStudent(newStudentDto));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
//        return ResponseEntity.ok("Deleted SuccessFully");
    }

    @PutMapping ("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,@RequestBody @Valid NewStudentDto newStudentDto ){

        return ResponseEntity.ok(studentService.updateStudet(id,newStudentDto));
    }

    @PatchMapping("/{id}")

    public ResponseEntity<NewStudentDto> partialUpdateStudent(@PathVariable Long id, @RequestBody Map<String,Object> update){
        return ResponseEntity.ok(studentService.paritialUpdateStudent(id,update));
    }





}
