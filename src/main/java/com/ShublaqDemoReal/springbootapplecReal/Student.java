package com.ShublaqDemoReal.springbootapplecReal;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "major")
    private String major;
    
    @Column(name = "grade")
    private Double grade;
    
    
    public Student() {}
    
    public Student(String name, String major, Double grade) {
        this.name = name;
        this.major = major;
        this.grade = grade;
    }
    
    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }
    
    public String getName() { 
        return name; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getMajor() { 
        return major; 
    }
    public void setMajor(String major) { 
        this.major = major; 
    }
    
    public Double getGrade() { 
        return grade; 
    }
    public void setGrade(Double grade) { 
        this.grade = grade; 
    }
}