package com.codeline.SpringBootOne.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String departmentName;
    private Date createDate;
    private Date updateDate;
    private Boolean isActive;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    List<Instructor> instructors;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    List<Course> courses;






}












