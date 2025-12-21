package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.MarkCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.MarkCreateResponse;
import com.codeline.SpringBootOne.Service.InstructorService;
import com.codeline.SpringBootOne.Service.MarkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/mark")
public class MarkController {
    @Autowired
    MarkService markService;

//    @PostMapping("/create")
//    public Mark create(@RequestBody Mark requestObj){
//        return markService.saveInstructor(requestObj);
//    }

    @PostMapping("/create")
    public MarkCreateResponse create(@RequestBody MarkCreateRequest requestObj) throws Exception{
        MarkCreateRequest.validCreateMarkRequest(requestObj);
        return markService.saveMark(requestObj);
    }

    @GetMapping("/getAll")
    public List<Mark> getAllMark(){
        return markService.getAllMark();
    }

    @GetMapping("/getById")
    public Mark getMarkById(@RequestParam Integer id) throws Exception{
        return markService.getById(id);
    }

    @PutMapping("/update")
    public Mark getMarkById(@RequestBody Mark updateObjFromUser) throws Exception{
        return markService.updateMark(updateObjFromUser);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMarkById(@PathVariable Integer id) throws Exception{
        markService.deleteMark(id);
        return "SUCCESS";
    }

}
