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
import com.codeline.SpringBootOne.RequestObjects.DepartmentCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.DepartmentCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    DepartmentRepository departmentRepository;

    @Autowired
    InstructorRepository instructorRepository;

    @Autowired
    CourseRepository courseRepository;

    public List<Department> getAllDepartment() {
        return departmentRepository.findAll();
    }

//    public Department saveDepartment(Department department){
//        department.setCreateDate(new Date());
//        department.setIsActive(Boolean.TRUE);
//        return departmentRepository.save(department);
//    }

    public DepartmentCreateResponse saveDepartment(DepartmentCreateRequest request) throws Exception {
        Department department = DepartmentCreateRequest.convertToDepartment(request);
        department.setCreateDate(new Date());
        department.setIsActive(Boolean.TRUE);


        List<Instructor> instructors = instructorRepository.getInstructorById(request.getInstructorId());
        if (HelperUtils.isNotNull(instructors)) {
            department.setInstructors(instructors);
        } else {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_MARK_ID_NOT_VALID);
        }

        List<Course> courses = courseRepository.getCourseByName(request.getCourseName());
        if (HelperUtils.isNotNull(courses)) {
            department.setCourses(courses);
        } else {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_COURSE_NAME_NOT_VALID);
        }
        return DepartmentCreateResponse.convertToDepartmentResponse(departmentRepository.save(department));
    }

    public Department updateDepartment(Department department) throws Exception {
        Department existingDepartment = departmentRepository.findById(department.getId()).get();

        if (existingDepartment != null && existingDepartment.getIsActive()) {
            department.setUpdateDate(new Date());
            return departmentRepository.save(department);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteDepartment(Integer id) throws Exception {
        Department existingDepartment = departmentRepository.findById(id).get();
        if (existingDepartment != null && existingDepartment.getIsActive()) {
            existingDepartment.setUpdateDate(new Date());
            existingDepartment.setIsActive(Boolean.FALSE);
            departmentRepository.save(existingDepartment);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Department getDepartmentById(Integer id) throws Exception {
        Department existingDepartment = departmentRepository.findById(id).get();
        if (existingDepartment != null && existingDepartment.getIsActive()) {
            return existingDepartment;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}
