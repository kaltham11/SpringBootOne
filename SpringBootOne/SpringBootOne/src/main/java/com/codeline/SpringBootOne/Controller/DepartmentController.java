package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
import com.codeline.SpringBootOne.RequestObjects.DepartmentCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.DepartmentCreateResponse;
import com.codeline.SpringBootOne.Service.CourseService;
import com.codeline.SpringBootOne.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    DepartmentService departmentService;

    @PostMapping("/create")
    public DepartmentCreateResponse create(@RequestBody DepartmentCreateRequest requestObj) throws Exception{
        DepartmentCreateRequest.validCreateDepartmentRequest(requestObj);
       return departmentService.saveDepartment(requestObj);
    }


    @GetMapping("/getAll")
    public List<Department> getAllDepartments() {
        return  departmentService.getAllDepartment();
    }

    @GetMapping("/getById")
    public Department getDepartmentByID(@RequestParam int id) throws Exception{
        return departmentService.getDepartmentById(id);
    }

    @PutMapping("/update")
    public Department updateDepartment(@RequestBody Department updateObjFromUser) throws Exception {
        return departmentService.updateDepartment(updateObjFromUser);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteDepartmentByID(@PathVariable Integer id) throws Exception{
        departmentService.deleteDepartment(id);
        return "SUCCESS";
    }

}
