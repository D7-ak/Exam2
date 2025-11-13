package com.example.exam.Controller;


import com.example.exam.ApiResponse.ApiResponse;
import com.example.exam.Models.Student;
import com.example.exam.Models.Teacher;
import com.example.exam.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        ArrayList<Student> all = studentService.getAll();
        if(all.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no students yet"));
        }
        return ResponseEntity.status(200).body(all);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNew(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.addNew(student);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id,@RequestBody @Valid Student student,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = studentService.updateStudent(id,student);
        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("student was no found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        boolean isDeleted = studentService.deleteStudent(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("student was no found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name){
        Student student = studentService.byName(name);
        if(student==null){
            return ResponseEntity.status(400).body(new ApiResponse("student was no found"));
        }
        return ResponseEntity.status(200).body(student);
    }

    @GetMapping("/get-by-major/{major}")
    public ResponseEntity<?> getByMajor(@PathVariable String major){
        ArrayList<Student> byMajor = studentService.byMajor(major);
        if(byMajor.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("student with major was no found"));
        }
        return ResponseEntity.status(200).body(byMajor);
    }
}
