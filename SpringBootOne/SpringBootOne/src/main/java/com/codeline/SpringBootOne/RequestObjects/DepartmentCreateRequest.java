package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Department;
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
public class DepartmentCreateRequest {
    private String departmentName;
    private List<Integer> instructorId;
    private List<String> courseName;

    public static Department convertToDepartment(DepartmentCreateRequest request) {
        Department department = new Department();
        department.setDepartmentName(request.getDepartmentName());
        return department;
    }


    public static void validCreateDepartmentRequest(DepartmentCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getDepartmentName()) || request.getDepartmentName().isBlank() || request.getDepartmentName().isEmpty()) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_DEPARTMENT_NAME_NOT_VALID);
        } else if (HelperUtils.isNull(request.getInstructorId()) || HelperUtils.isListEmpty(request.getInstructorId())) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }/*else if (HelperUtils.isNull(request.getCourseName()) || HelperUtils.isListEmpty(request.getCourseName())) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_COURSE_NAME_NOT_VALID);
        }*/
    }
}
