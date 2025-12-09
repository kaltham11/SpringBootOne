package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Department;
import com.codeline.SpringBootOne.Entities.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository <Department, Integer> {
    @Query("SELECT dep FROM Department dep WHERE dep.id=:id AND dep.isActive=true")
    Department getDepartmentById(Integer id);
}
