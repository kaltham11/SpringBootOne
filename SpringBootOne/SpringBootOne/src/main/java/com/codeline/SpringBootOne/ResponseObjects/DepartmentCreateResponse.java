package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentCreateResponse {
    private Integer departmentID;
    private String departmentName;
    private List<Integer> departmentInstructorId;
    private List<String> departmentCourseName;

    public static DepartmentCreateResponse convertToDepartmentResponse(Department entity) {
        return DepartmentCreateResponse.builder().
                departmentID(entity.getId())
                .departmentName(entity.getDepartmentName())
                .departmentCourseName(entity.getCourses().stream().map(Course::getCourseName).toList())
                .departmentInstructorId(entity.getInstructors().stream().map(Instructor::getId).toList()).build();
    }
}
