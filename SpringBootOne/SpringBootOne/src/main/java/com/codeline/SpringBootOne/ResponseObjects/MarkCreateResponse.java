package com.codeline.SpringBootOne.ResponseObjects;

import com.codeline.SpringBootOne.Entities.Course;
import com.codeline.SpringBootOne.Entities.Mark;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MarkCreateResponse {
    private Integer markId;
    private String markStudentName;
    private Double markScore;
    private String markGrade;
    private Integer markCourseId;

    public static MarkCreateResponse convertToMarkResponse(Mark entity) {
        return MarkCreateResponse.builder().
                markId(entity.getId())
                .markStudentName(entity.getStudentName())
                .markGrade(entity.getGrade())
                .markScore(entity.getScore())
                .markCourseId(entity.getCourse().getId()).build();

    }
}
