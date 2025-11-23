package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
public class CourseController {

    @Autowired
    CourseService courseService;

    @PostMapping("create")
    public Course create(@RequestBody Course requestObj) {
        Course course=courseService.saveCourse(requestObj);
        return course;
    }

    @GetMapping("getAll")
    public List<Course> getAllCourses() {
        List<Course> courseList = courseService.getAllCourse();
        return courseList;
    }

    @GetMapping("getById")
    public Course getCoursesByID(@RequestParam int id) throws Exception{
      return courseService.getCourseById(id);
    }

    @PutMapping("update")
    public Course updateCourses(@RequestBody Course updateObjFromUser) throws Exception {
       return courseService.updateCourse(updateObjFromUser);
    }


    @DeleteMapping("delete/{id}")
    public String deleteCoursesByID(@PathVariable Integer id) throws Exception{
        courseService.deleteCourse(id);
        return "SUCCESS";
    }


}
