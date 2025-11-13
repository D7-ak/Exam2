package com.example.exam.Service;

import com.example.exam.Models.Teacher;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.security.Provider;
import java.util.ArrayList;
import java.util.Date;

@Data
@AllArgsConstructor
@Service
public class TeacherService {
    ArrayList<Teacher> teachers = new ArrayList<>();


    public ArrayList<Teacher> getAll(){
        return teachers;
    }

    public void addNew(Teacher teacher){
        this.teachers.add(teacher);
    }

    public boolean updateTeacher(String id, Teacher teacher){
        for(int i =0;i<this.teachers.size();i++){
            if(this.teachers.get(i).getId().equals(id)){
                this.teachers.set(i,teacher);
                return true;
            }
        }
        return false;
    }

    public boolean deleteTeacher(String id){
        for(int i =0;i<this.teachers.size();i++){
            if(this.teachers.get(i).getId().equals(id)){
                this.teachers.remove(i);
                return true;
            }
        }
        return false;
    }

    public Teacher getById(String id){
        for(int i =0;i<this.teachers.size();i++){
            if(this.teachers.get(i).getId().equals(id)){

                return this.teachers.get(i);
            }
        }
        return null;
    }

    public ArrayList<Teacher> bySalary(int salary){
        ArrayList<Teacher> bySalary = new ArrayList<>();
        for(int i =0;i<this.teachers.size();i++){
            if(this.teachers.get(i).getSalary()>=salary){
                bySalary.add(this.teachers.get(i));
            }
        }
        return bySalary;
    }




}
