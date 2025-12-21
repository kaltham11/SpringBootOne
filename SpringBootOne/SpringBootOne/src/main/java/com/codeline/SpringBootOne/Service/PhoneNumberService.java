package com.codeline.SpringBootOne.Service;

import com.codeline.SpringBootOne.Entities.*;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import com.codeline.SpringBootOne.Repositories.PhoneNumberRepository;
import com.codeline.SpringBootOne.Repositories.StudentRepository;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.PhoneNumberCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.PhoneNumberCreateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PhoneNumberService {
    @Autowired
    PhoneNumberRepository phoneNumberRepository;
    @Autowired
    StudentRepository studentRepository;


    public PhoneNumberCreateResponse savePhoneNumber(PhoneNumberCreateRequest request) throws Exception {
        PhoneNumber phoneNumber = PhoneNumberCreateRequest.convertToPhoneNumber(request);
        phoneNumber.setCreatedDate(new Date());
        phoneNumber.setIsActive(Boolean.TRUE);


        //Student student = studentRepository.getStudentById(request.getStudentId());
/*        if (HelperUtils.isNotNull(student)) {
            phoneNumber.setStudent(student);
        } else {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_STUDENT_ID_NOT_VALID);
        }*/

        return PhoneNumberCreateResponse.convertToPhoneNumberResponse(phoneNumberRepository.save(phoneNumber));
    }

    public PhoneNumber updatePhoneNumber(PhoneNumber phoneNumber) throws Exception {
        PhoneNumber existingPhoneNumber = phoneNumberRepository.findById(phoneNumber.getId()).get();

        if (existingPhoneNumber != null && existingPhoneNumber.getIsActive()) {
            phoneNumber.setUpdatedDate(new Date());
            return phoneNumberRepository.save(phoneNumber);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deletePhoneNumber(Integer id) throws Exception {
        PhoneNumber existingPhoneNumber = phoneNumberRepository.findById(id).get();
        if (existingPhoneNumber != null && existingPhoneNumber.getIsActive()) {
            existingPhoneNumber.setUpdatedDate(new Date());
            existingPhoneNumber.setIsActive(Boolean.FALSE);
            phoneNumberRepository.save(existingPhoneNumber);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }



}

