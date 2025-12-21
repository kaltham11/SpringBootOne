package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Address;
import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.PhoneNumber;
import com.codeline.SpringBootOne.Entities.Student;
import com.codeline.SpringBootOne.Helper.Constants;
import com.codeline.SpringBootOne.Helper.HelperUtils;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Builder
@Data
@Table
@NoArgsConstructor
@AllArgsConstructor
public class StudentCreateRequest {
    private String studentFirstName;
    private String studentLastName;
    private String studentEmail;
    private Date studentDateOfBirth;
    private String studentGender;
    private List<Integer> studentPhoneNumbersId;
    private Integer studentAddressId;

    public static Student convertToStudent(StudentCreateRequest request) {
        Student student = new Student();
        student.setFirstName(request.getStudentFirstName());
        student.setLastName(request.getStudentLastName());
        student.setEmail(request.getStudentEmail());
        student.setDateOfBirth(request.getStudentDateOfBirth());
        student.setGender(request.getStudentGender());
        return student;
    }

    public static void validCreateStudentRequest(StudentCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getStudentFirstName()) || request.getStudentFirstName().isBlank() || request.getStudentFirstName().isEmpty()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_NAME_NOT_VALID);
        }if (HelperUtils.isNull(request.getStudentLastName()) || request.getStudentLastName().isBlank() || request.getStudentLastName().isEmpty()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_NAME_NOT_VALID);
        }
        else if (HelperUtils.isNull(request.getStudentEmail()) || request.getStudentEmail().isBlank() || request.getStudentEmail().isEmpty()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_EMAIL_NOT_VALID);
        }else if (HelperUtils.isNull(request.getStudentGender()) || request.getStudentGender().isBlank() || request.getStudentGender().isEmpty()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_GENDER_NOT_VALID);
        }
        else if (HelperUtils.isNull(request.getStudentDateOfBirth()) || request.getStudentDateOfBirth().after(new Date())) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_DOB_NOT_VALID);
        } else if (HelperUtils.isNull(request.getStudentAddressId()) || request.getStudentAddressId() <= 0) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_ADDRESS_ID_NOT_VALID);
        } else if (HelperUtils.isNull(request.getStudentPhoneNumbersId()) || HelperUtils.isListEmpty(request.getStudentPhoneNumbersId())) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_PHONE_NUMBER_ID_NOT_VALID);
        }
    }
}
