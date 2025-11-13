package com.example.exam.Models;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty
    private String id;
    @NotEmpty
    private String name;
    @NotNull
    private int age;
    @NotEmpty
    private String major;
}
