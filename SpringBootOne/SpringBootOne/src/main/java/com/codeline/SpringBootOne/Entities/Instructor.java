package com.codeline.SpringBootOne.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Instructor")
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String instructorName;
    private Date createDate;
    private Date updateDate;
    private Boolean isActive;


    @OneToOne
    Course course;

    @ManyToOne
    Department department;


}
