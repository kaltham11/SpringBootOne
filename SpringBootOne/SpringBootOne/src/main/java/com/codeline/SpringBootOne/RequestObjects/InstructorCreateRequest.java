package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Instructor;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstructorCreateRequest {
    private String instructorName;



    public static Instructor convertToInstructor(InstructorCreateRequest request) {
        Instructor instructor = new Instructor();
        instructor.setInstructorName(request.getInstructorName());
        return instructor;
    }

    public static void validCreateInstructorRequest(InstructorCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getInstructorName()) || request.getInstructorName().isBlank() || request.getInstructorName().isEmpty()) {
            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_NAME_NOT_VALID);
        }
    }

}
