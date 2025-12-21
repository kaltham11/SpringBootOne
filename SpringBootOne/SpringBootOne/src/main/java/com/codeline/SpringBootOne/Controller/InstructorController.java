package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.InstructorCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.InstructorCreateResponse;
import com.codeline.SpringBootOne.Service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/instructor")
public class InstructorController {
    @Autowired
    InstructorService instructorService;

//   @PostMapping("/create")
//    public Instructor create(@RequestBody Instructor requestObj){
//       return instructorService.saveInstructor(requestObj);
//   }

    @PostMapping("/create")
    public InstructorCreateResponse create(@RequestBody InstructorCreateRequest requestObj) throws Exception {
        InstructorCreateRequest.validCreateInstructorRequest(requestObj);
        return instructorService.saveInstructor(requestObj);
    }

    @GetMapping("/getAll")
    public List<Instructor> getAllInstructor() {
        return instructorService.getAllInstructor();
    }

    @GetMapping("/getById")
    public Instructor getInstructorById(@RequestParam Integer id) throws Exception {
        return instructorService.getById(id);
    }

    @PutMapping("/update")
    public Instructor getInstructorById(@RequestBody Instructor updateObjFromUser) throws Exception {
        return instructorService.updateInstructor(updateObjFromUser);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteInstructorById(@PathVariable Integer id) throws Exception {
        instructorService.deleteInstructor(id);
        return "SUCCESS";
    }
}
