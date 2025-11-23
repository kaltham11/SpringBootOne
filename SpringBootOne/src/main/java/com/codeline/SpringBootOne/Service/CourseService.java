package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }

    public Course saveCourse(Course course){
        course.setCreateDate(new Date());
        course.setIsActive(Boolean.TRUE);
        return courseRepository.save(course);
    }

    public Course updateCourse(Course course) throws Exception{
        Course existingCourse=courseRepository.findById(course.getId()).get();

        if(existingCourse !=null && existingCourse.getIsActive()){
            course.setUpdateDate(new Date());
            return courseRepository.save(course);
        }else{
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteCourse(Integer id) throws Exception{
        Course existingCourse=courseRepository.findById(id).get();
        if(existingCourse!=null && existingCourse.getIsActive()){
            existingCourse.setUpdateDate(new Date());
            existingCourse.setIsActive(Boolean.FALSE);
            courseRepository.save(existingCourse);
        }else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Course getCourseById(Integer id) throws Exception{
        Course existingCourse=courseRepository.findById(id).get();
        if(existingCourse!=null && existingCourse.getIsActive()){
            return existingCourse;
        }else{
            throw new Exception("BAD REQUEST");
        }
    }
}
