package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository <Course, Integer> {
    @Query("SELECT c FROM Course c WHERE c.courseName IN (:names) AND c.isActive=true")
    List<Course> getCourseByName(List<String> names);

    @Query("SELECT c FROM Course c WHERE c.id=:id AND c.isActive=true")
    Course getCourseById(Integer id);
}
