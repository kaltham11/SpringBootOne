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
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.InstructorCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.InstructorCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class InstructorService {
    @Autowired
    InstructorRepository instructorRepository;
    @Autowired
    CourseRepository courseRepository;
    @Autowired
    DepartmentRepository departmentRepository;

//    public Instructor saveInstructor(Instructor instructor){
//        instructor.setCreateDate(new Date());
//        instructor.setIsActive(Boolean.TRUE);
//        return instructorRepository.save(instructor);
//    }

    public InstructorCreateResponse saveInstructor(InstructorCreateRequest request) throws Exception {
        Instructor instructor = InstructorCreateRequest.convertToInstructor(request);
        instructor.setCreateDate(new Date());
        instructor.setIsActive(Boolean.TRUE);


        Course course = courseRepository.getCourseById(request.getInstructorCoursesId());
        if (HelperUtils.isNotNull(course)) {
            instructor.setCourse(course);
        } else {
            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_COURSE_ID_NOT_VALID);
        }

        Department department = departmentRepository.getDepartmentById(request.getInstructorDepartmentId());
        if (HelperUtils.isNotNull(department)) {
            instructor.setDepartment(department);
        } else {
            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
        }
        return InstructorCreateResponse.convertToInstructorResponse(instructorRepository.save(instructor));
    }

    public List<Instructor> getAllInstructor(){
        return instructorRepository.findAll();
    }

    public Instructor getById(Integer id) throws Exception{
        Instructor existingInstructor=instructorRepository.findById(id).get();
        if(existingInstructor!=null && existingInstructor.getIsActive()){
            return existingInstructor;
        }else{
            throw new Exception("Bad Request");
        }
    }

    public Instructor updateInstructor(Instructor instructor)throws Exception{
        Instructor existingInstructor=instructorRepository.findById(instructor.getId()).get();
        if(existingInstructor!=null && existingInstructor.getIsActive()){
            instructor.setUpdateDate(new Date());
            return instructorRepository.save(instructor);
        }else{
            throw new Exception("Bad Request");
        }
    }

    public Instructor deleteInstructor(Integer id)throws Exception{
        Instructor existingInstructor=instructorRepository.findById(id).get();
        if(existingInstructor!=null && existingInstructor.getIsActive()){
            existingInstructor.setUpdateDate(new Date());
            existingInstructor.setIsActive(Boolean.FALSE);
            return instructorRepository.save(existingInstructor);
        }else{
            throw new Exception("Bad Request");
        }
    }
}
