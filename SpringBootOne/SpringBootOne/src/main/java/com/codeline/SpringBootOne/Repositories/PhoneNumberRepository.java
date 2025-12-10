package com.codeline.SpringBootOne.Repositories;

import com.codeline.SpringBootOne.Entities.Mark;
import com.codeline.SpringBootOne.Entities.PhoneNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Integer> {
    @Query("SELECT ph FROM PhoneNumber ph WHERE ph.isActive=true AND ph.id IN (:id) ")
    List<PhoneNumber> getPhonsById(List<Integer> id);
}
