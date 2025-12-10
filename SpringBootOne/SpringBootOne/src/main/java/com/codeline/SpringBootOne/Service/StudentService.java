package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.*;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import com.codeline.SpringBootOne.Repositories.AddressRepository;
import com.codeline.SpringBootOne.Repositories.PhoneNumberRepository;
import com.codeline.SpringBootOne.Repositories.StudentRepository;
import com.codeline.SpringBootOne.RequestObjects.StudentCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.StudentCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentRepository;
    @Autowired
    AddressRepository addressRepository;
    @Autowired
    PhoneNumberRepository phoneNumberRepository;

    public List<Student> getAllStudent() {
        return studentRepository.findAll();
    }

    public StudentCreateResponse saveStudent(StudentCreateRequest request) throws Exception {
        Student student = StudentCreateRequest.convertToStudent(request);
        student.setCreatedDate(new Date());
        student.setIsActive(Boolean.TRUE);


        Address address = addressRepository.getAddressById(request.getStudentAddressId());
        if (HelperUtils.isNotNull(address)) {
            student.setAddress(address);
        } else {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_ADDRESS_ID_NOT_VALID);
        }


        List<PhoneNumber> phoneNumbers = phoneNumberRepository.getPhonsById(request.getStudentPhoneNumbersId());
        if (HelperUtils.isNotNull(phoneNumbers)) {
            student.setPhoneNumbers(phoneNumbers);
        } else {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_PHONE_NUMBER_ID_NOT_VALID);
        }
        return StudentCreateResponse.convertToStudentResponse(studentRepository.save(student));
    }

    public Student updateStudent(Student student) throws Exception {
        Student existingStudent = studentRepository.findById(student.getId()).get();

        if (existingStudent != null && existingStudent.getIsActive()) {
            student.setUpdatedDate(new Date());
            return studentRepository.save(student);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteStudent(Integer id) throws Exception {
        Student existingStudent = studentRepository.findById(id).get();
        if (existingStudent != null && existingStudent.getIsActive()) {
            existingStudent.setUpdatedDate(new Date());
            existingStudent.setIsActive(Boolean.FALSE);
            studentRepository.save(existingStudent);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Student getStudentById(Integer id) throws Exception {
        Student existingStudent = studentRepository.findById(id).get();
        if (existingStudent != null && existingStudent.getIsActive()) {
            return existingStudent;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

}
