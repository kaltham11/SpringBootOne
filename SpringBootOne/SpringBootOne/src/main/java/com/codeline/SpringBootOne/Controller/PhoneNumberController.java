package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.PhoneNumber;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.PhoneNumberCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.PhoneNumberCreateResponse;
import com.codeline.SpringBootOne.Service.CourseService;
import com.codeline.SpringBootOne.Service.PhoneNumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/PhoneNumber")
public class PhoneNumberController {
    @Autowired
    PhoneNumberService phoneNumberService;

    @PostMapping("/create")
    public PhoneNumberCreateResponse create(@RequestBody PhoneNumberCreateRequest requestObj) throws Exception{
        PhoneNumberCreateRequest.validCreatePhoneNumberRequest(requestObj);
        return phoneNumberService.savePhoneNumber(requestObj);
    }


    @PutMapping("/update")
    public PhoneNumber updatePhoneNumber(@RequestBody PhoneNumber updateObjFromUser) throws Exception {
        return phoneNumberService.updatePhoneNumber(updateObjFromUser);
    }


    @DeleteMapping("/delete/{id}")
    public String deletePhoneNumberByID(@PathVariable Integer id) throws Exception{
        phoneNumberService.deletePhoneNumber(id);
        return "SUCCESS";
    }


}
