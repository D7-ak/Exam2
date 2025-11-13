package com.example.exam.Service;

import com.example.exam.Models.Student;
import com.example.exam.Models.Teacher;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Service
public class StudentService {
    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getAll(){
        return this.students;
    }

    public void addNew(Student student){
        this.students.add(student);
    }

    public boolean updateStudent(String id, Student student){
        for(int i =0;i<this.students.size();i++){
            if(this.students.get(i).getId().equals(id)){
                this.students.set(i,student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id){
        for(int i =0;i<this.students.size();i++){
            if(this.students.get(i).getId().equals(id)){
                this.students.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student byName(String name){
        for(int i =0;i<this.students.size();i++){
            if(this.students.get(i).getName().equals(name)){
                return this.students.get(i);
            }
        }
        return null;
    }

    public ArrayList<Student> byMajor(String major){
        ArrayList<Student> byMajor = new ArrayList<>();
        for(int i =0;i<this.students.size();i++){
            if(this.students.get(i).getMajor().equals(major)){
                byMajor.add(this.students.get(i));
            }
        }
        return byMajor;
    }



}
