package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Entities.Mark;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstructorCreateResponse {
    private Integer instructorId;
    private String instructorName;
    private Integer instructorCoursesId;
    private Integer instructorDepartmentId;

    public static InstructorCreateResponse convertToInstructorResponse(Instructor entity) {
        return InstructorCreateResponse.builder().
                instructorId(entity.getId())
                .instructorName(entity.getInstructorName())
                .instructorCoursesId(entity.getCourse().getId())
                .instructorDepartmentId(entity.getDepartment().getId()).build();
    }
}
