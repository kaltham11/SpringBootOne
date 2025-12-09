package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseCreateRequest {

    private String courseName;
    private String courseCategory;
    private Integer courseDurationHour;
    private Integer instructorId;
    private Integer departmentId;
    private List<Integer> markId;


    public static Course convertToCourse(CourseCreateRequest request) {
        Course course = new Course();
        course.setCourseName(request.getCourseName());
        course.setCategory(request.getCourseCategory());
        course.setDurationHour(request.getCourseDurationHour());
        return course;
    }

    public static void validCreateCourseRequest(CourseCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getCourseName()) || request.getCourseName().isBlank() || request.getCourseName().isEmpty()) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_NAME_NOT_VALID);
        } else if (HelperUtils.isNull(request.getCourseCategory()) || request.getCourseCategory().isBlank() || request.getCourseCategory().isEmpty()) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_CATEGORY_NOT_VALID);
        } else if (HelperUtils.isNull(request.getCourseDurationHour()) || request.getCourseDurationHour() <= Constants.COURSE_DURATION_HOUR_LOWER_LIMIT ||
                request.getCourseDurationHour() > Constants.COURSE_DURATION_HOUR_UPPER_LIMIT) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_DURATION_HOUR_NOT_VALID);
        } else if (HelperUtils.isNull(request.getInstructorId()) || request.getInstructorId() <= 0) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }else if (HelperUtils.isNull(request.getDepartmentId()) || request.getDepartmentId() <= 0) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
        } else if (HelperUtils.isNull(request.getMarkId()) || HelperUtils.isListEmpty(request.getMarkId())) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_MARK_ID_NOT_VALID);
        }
    }
}
