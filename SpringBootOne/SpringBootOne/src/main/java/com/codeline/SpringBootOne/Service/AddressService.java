package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.*;
import com.codeline.SpringBootOne.Repositories.AddressRepository;
import com.codeline.SpringBootOne.RequestObjects.AddressCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.AddressCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AddressService {
    @Autowired
    AddressRepository addressRepository;


    public AddressCreateResponse updateAddress(AddressCreateRequest request) throws Exception {
        Address existingAddress = addressRepository.getAddressById(request.getId());


        if (existingAddress != null && existingAddress.getIsActive()) {
            existingAddress = AddressCreateRequest.convertToAddress(request);
            existingAddress.setUpdatedDate(new Date());
            return AddressCreateResponse.convertToAddressResponse(addressRepository.save(existingAddress));
        } else {
            throw new Exception("BAD REQUEST");
        }


//    public CourseCreateResponse saveCourse(CourseCreateRequest request) throws Exception {
//        Course course = CourseCreateRequest.convertToCourse(request);
//        course.setCreateDate(new Date());
//        course.setIsActive(Boolean.TRUE);
//
//
//        Instructor instructor = instructorRepository.getInstructorById(request.getInstructorId());
//        if (HelperUtils.isNotNull(instructor)) {
//            course.setInstructor(instructor);
//        } else {
//            throw new Exception(Constants.COURSE_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
//        }
//
//        Department department = departmentRepository.getDepartmentById(request.getDepartmentId());
//        if (HelperUtils.isNotNull(department)) {
//            course.setDepartment(department);
//        } else {
//            throw new Exception(Constants.COURSE_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
//        }
//
//
//        List<Mark> marks = markRepository.getMarkById(request.getMarkId());
//        if (HelperUtils.isNotNull(marks)) {
//            course.setMarks(marks);
//        } else {
//            throw new Exception(Constants.COURSE_CREATE_REQUEST_MARK_ID_NOT_VALID);
//        }
//        return CourseCreateResponse.convertToCourseResponse(courseRepository.save(course));
//    }

//    public Address updateAddress(Address address) throws Exception {
//        Address existingAddress = addressRepository.findById(address.getId()).get();
//
//
//        if (existingAddress != null && existingAddress.getIsActive()) {
//            address.setUpdatedDate(new Date());
//            return addressRepository.save(address);
//        } else {
//            throw new Exception("BAD REQUEST");
//        }


    }





}
