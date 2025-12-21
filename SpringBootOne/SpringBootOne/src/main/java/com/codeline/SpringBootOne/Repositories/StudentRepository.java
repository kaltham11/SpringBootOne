package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
    @Query("SELECT s FROM Student s WHERE s.id=:id AND s.isActive=true")
    Student getStudentById(Integer id);
}
