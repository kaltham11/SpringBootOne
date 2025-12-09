package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Course;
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
public class CourseCreateResponse {
    private Integer courseId;
    private String courseName;
    private  String courseCategory;
    private Integer courseDurationHour;
    private Integer courseInstructorId;
    private Integer courseDepartmentId;
    private List<Integer> courseMarkId;

    public static CourseCreateResponse convertToCourseResponse(Course entity) {
        return CourseCreateResponse.builder().
                courseId(entity.getId())
                .courseName(entity.getCourseName())
                .courseCategory(entity.getCategory())
                .courseDurationHour(entity.getDurationHour())
                .courseInstructorId(entity.getInstructor().getId())
                .courseDepartmentId(entity.getDepartment().getId())
                .courseMarkId(entity.getMarks().stream().map(Mark::getId).toList()).build();

    }
}
