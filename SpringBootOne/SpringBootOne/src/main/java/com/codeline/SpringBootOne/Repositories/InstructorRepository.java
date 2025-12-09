package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
    @Query("SELECT ins FROM Instructor ins WHERE ins.id=:id AND ins.isActive=true")
    Instructor getInstructorById(Integer id);

    @Query("SELECT ins FROM Instructor ins WHERE ins.isActive=true AND ins.id IN (:id) ")
    List<Instructor> getInstructorById(List<Integer> id);
}
