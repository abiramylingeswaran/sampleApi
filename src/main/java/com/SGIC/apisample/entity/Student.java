package com.SGIC.apisample.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

   
    @ManyToOne
    @JoinColumn(name = "school_id")
    private School school;

 
    @OneToOne
    @JoinColumn(name = "profile_id")
    private StudentProfile profile;

   
    @ManyToMany
    @JoinTable(
            name = "student_course",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}