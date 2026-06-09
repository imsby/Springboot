package com.grade.entity;

import lombok.Data;

@Data
public class Student {
    private Integer id;
    private String studentId;
    private String name;
    private String gender;
    private String className;
}