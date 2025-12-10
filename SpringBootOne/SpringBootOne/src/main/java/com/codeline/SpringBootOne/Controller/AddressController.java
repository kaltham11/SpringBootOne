package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Address;
import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.RequestObjects.AddressCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.AddressCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.Service.AddressService;
import com.codeline.SpringBootOne.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Address")
public class AddressController {
    @Autowired
    AddressService addressService;

//    @PostMapping("/create")
//    public CourseCreateResponse create(@RequestBody CourseCreateRequest requestObj) throws Exception{
//        CourseCreateRequest.validCreateCourseRequest(requestObj);
//        return courseService.saveCourse(requestObj);
//    }


    @PutMapping("/update")
    public AddressCreateResponse updateAddress(@RequestBody AddressCreateRequest updateObjFromUser) throws Exception {
        AddressCreateRequest.validCreateAddressRequest(updateObjFromUser);
        return addressService.updateAddress(updateObjFromUser);
    }


}
