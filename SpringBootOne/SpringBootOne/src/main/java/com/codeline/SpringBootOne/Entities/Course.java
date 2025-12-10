package com.codeline.SpringBootOne.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String courseName;
    private String category;
    private Integer durationHour;
    private Date createDate;
    private Date updateDate;
    private Boolean isActive;

    @OneToOne(mappedBy = "course", cascade = CascadeType.ALL)
    Instructor instructor;


    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    List<Mark> marks;

    @ManyToOne
    Department department;




}
