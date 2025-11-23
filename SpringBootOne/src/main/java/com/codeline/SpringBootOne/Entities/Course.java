package com.codeline.SpringBootOne.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

import java.util.Date;
@Data
@Builder
@Entity
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Integer id;

    String courseName;
    String category;
    Integer durationHour;
    Date createDate;
    Date updateDate;
    Boolean isActive;

}
