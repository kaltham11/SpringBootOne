package com.codeline.SpringBootOne.RequestObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Mark;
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
public class MarkCreateRequest {
    private String markStudentName;
    private Double markScore;
    private String markGrade;
    private Integer markCourseId;

    public static Mark convertToMark(MarkCreateRequest request) {
       Mark mark = new Mark();
        mark.setStudentName(request.getMarkStudentName());
        mark.setScore(request.getMarkScore());
        mark.setGrade(request.getMarkGrade());
        return mark;
    }

    public static void validCreateMarkRequest(MarkCreateRequest request) throws Exception {
        if (HelperUtils.isNull(request.getMarkStudentName()) || request.getMarkStudentName().isBlank() || request.getMarkStudentName().isEmpty()) {
            throw new Exception(Constants.MARK_CREATE_REQUEST_NAME_NOT_VALID);
        } else if (HelperUtils.isNull(request.getMarkGrade()) || request.getMarkGrade().isBlank() || request.getMarkGrade().isEmpty()) {
            throw new Exception(Constants.MARK_CREATE_REQUEST_MARK_GRADE_VALID);
        } else if (HelperUtils.isNull(request.getMarkScore()) || request.getMarkScore() < Constants.MARK_GRADE_LOWER_LIMIT ||
                request.getMarkScore() > Constants.MARK_GRADE_UPPER_LIMIT) {
            throw new Exception(Constants.MARK_CREATE_REQUEST_MARK_SCORE_NOT_VALID);
        } else if (HelperUtils.isNull(request.getMarkCourseId()) || request.getMarkCourseId() <= 0) {
            throw new Exception(Constants.MARK_CREATE_REQUEST_COURSE_ID_NOT_VALID);
            }
    }
}
