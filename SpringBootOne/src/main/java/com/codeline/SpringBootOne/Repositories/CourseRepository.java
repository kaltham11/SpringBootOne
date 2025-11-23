package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository <Course, Integer> {
}
