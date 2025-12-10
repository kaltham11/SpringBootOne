package com.codeline.SpringBootOne.Controller;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Student;
import com.codeline.SpringBootOne.RequestObjects.CourseCreateRequest;
import com.codeline.SpringBootOne.RequestObjects.StudentCreateRequest;
import com.codeline.SpringBootOne.ResponseObjects.CourseCreateResponse;
import com.codeline.SpringBootOne.ResponseObjects.StudentCreateResponse;
import com.codeline.SpringBootOne.Service.CourseService;
import com.codeline.SpringBootOne.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping("/create")
    public StudentCreateResponse create(@RequestBody StudentCreateRequest requestObj) throws Exception{
        StudentCreateRequest.validCreateStudentRequest(requestObj);
        return studentService.saveStudent(requestObj);
    }

    @GetMapping("/getAll")
    public List<Student> getAllStudents() {
        List<Student> studentList = studentService.getAllStudent();
        return studentList;
    }

    @GetMapping("/getById")
    public Student getStudentByID(@RequestParam int id) throws Exception{
        return studentService.getStudentById(id);
    }

    @PutMapping("/update")
    public Student updateStudent(@RequestBody Student updateObjFromUser) throws Exception {
        return studentService.updateStudent(updateObjFromUser);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteStudentByID(@PathVariable Integer id) throws Exception{
        studentService.deleteStudent(id);
        return "SUCCESS";
    }


}
