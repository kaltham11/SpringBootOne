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
@Table(name = "Mark")
public class Mark {
  @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String studentName;
    private Double score;
    private String grade;
    private Date createDate;
    private Date updateDate;
    private Boolean isActive;

  @ManyToOne
    Course course;
}
