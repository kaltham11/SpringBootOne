package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import com.codeline.SpringBootOne.Repositories.CourseRepository;
import com.codeline.SpringBootOne.Repositories.DepartmentRepository;
import com.codeline.SpringBootOne.Repositories.InstructorRepository;
import com.codeline.SpringBootOne.Repositories.MarkRepository;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    @Autowired
    InstructorRepository instructorRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    MarkRepository markRepository;


    public List<Course> getAllCourse() {
        return courseRepository.findAll();
    }

//    public Course saveCourse(Course course){
//        course.setCreateDate(new Date());
//        course.setIsActive(Boolean.TRUE);
//        return courseRepository.save(course);
//    }

    public Course updateCourse(Course course) throws Exception {
        Course existingCourse = courseRepository.findById(course.getId()).get();

        if (existingCourse != null && existingCourse.getIsActive()) {
            course.setUpdateDate(new Date());
            return courseRepository.save(course);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteCourse(Integer id) throws Exception {
        Course existingCourse = courseRepository.findById(id).get();
        if (existingCourse != null && existingCourse.getIsActive()) {
            existingCourse.setUpdateDate(new Date());
            existingCourse.setIsActive(Boolean.FALSE);
            courseRepository.save(existingCourse);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Course getCourseById(Integer id) throws Exception {
        Course existingCourse = courseRepository.findById(id).get();
        if (existingCourse != null && existingCourse.getIsActive()) {
            return existingCourse;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public CourseCreateResponse saveCourse(CourseCreateRequest request) throws Exception {
        Course course = CourseCreateRequest.convertToCourse(request);
        course.setCreateDate(new Date());
        course.setIsActive(Boolean.TRUE);


        Instructor instructor = instructorRepository.getInstructorById(request.getInstructorId());
        if (HelperUtils.isNotNull(instructor)) {
            course.setInstructor(instructor);
        } else {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }

        //Department department = departmentRepository.getDepartmentById(request.getDepartmentId());
/*        if (HelperUtils.isNotNull(department)) {
            course.setDepartment(department);
        } else {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
        }*/


/*        List<Mark> marks = markRepository.getMarkById(request.getMarkId());
        if (HelperUtils.isNotNull(marks)) {
            course.setMarks(marks);
        } else {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_MARK_ID_NOT_VALID);
        }*/
        return CourseCreateResponse.convertToCourseResponse(courseRepository.save(course));
    }
}
