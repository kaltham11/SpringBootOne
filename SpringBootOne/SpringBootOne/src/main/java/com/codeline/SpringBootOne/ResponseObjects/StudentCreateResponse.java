package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Mark;
import com.codeline.SpringBootOne.Entities.PhoneNumber;
import com.codeline.SpringBootOne.Entities.Student;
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

public class StudentCreateResponse {
        private Integer studentId;
        private String studentFirstName;
        private String studentLastName;
        private String studentEmail;
        private Date studentDateOfBirth;
        private String studentGender;
        private Boolean isActive;
        private Date createdDate;
        private Date updatedDate;
        private List<Integer> studentPhoneNumbersId;
        private Integer studentAddressId;

    public static StudentCreateResponse convertToStudentResponse(Student entity) {
        return StudentCreateResponse.builder().
                studentId(entity.getId())
                .studentFirstName(entity.getFirstName())
                .studentLastName(entity.getLastName())
                .studentEmail(entity.getEmail())
                .studentDateOfBirth(entity.getDateOfBirth())
                .studentGender(entity.getGender())
                .studentAddressId(entity.getAddress().getId())
                .studentPhoneNumbersId(entity.getPhoneNumbers().stream().map(PhoneNumber::getId).toList()).build();

    }
}
