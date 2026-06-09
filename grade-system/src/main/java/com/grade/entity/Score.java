package com.grade.entity;

import lombok.Data;

@Data
public class Score {
    private Integer id;
    private String studentId;
    private String name;
    private String className;
    private String course;
    private Integer score;
    private String semester;
}