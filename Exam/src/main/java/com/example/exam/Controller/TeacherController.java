package com.example.exam.Controller;

import com.example.exam.ApiResponse.ApiResponse;
import com.example.exam.Models.Teacher;
import com.example.exam.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;


    @GetMapping("/get")
    public ResponseEntity<?> getAll(){
        ArrayList<Teacher> all = teacherService.getAll();
        if(all.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there is no teachers yet"));
        }
        return ResponseEntity.status(200).body(all);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addNew(@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.addNew(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id,@RequestBody @Valid Teacher teacher,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = teacherService.updateTeacher(id,teacher);
        if(!isUpdated){
            return ResponseEntity.status(400).body(new ApiResponse("teacher was no found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        boolean isDeleted = teacherService.deleteTeacher(id);
        if(!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("teacher was no found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("deleted successfully"));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        Teacher teacher = teacherService.getById(id);
        if(teacher==null){
            return ResponseEntity.status(400).body(new ApiResponse("teacher was no found"));
        }
        return ResponseEntity.status(200).body(teacher);
    }

    @GetMapping("/by-salary/{salary}")
    public ResponseEntity<?> getBySalary(@PathVariable int salary){
        ArrayList<Teacher> bySalary = teacherService.bySalary(salary);
        if(bySalary.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("teachers with salary was no found"));
        }
        return ResponseEntity.status(200).body(bySalary);
    }




}
