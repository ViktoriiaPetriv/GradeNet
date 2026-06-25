package org.bachelor.recordbook.model;

import lombok.Data;

@Data
public class StudentGrade {
    private Long studentExternalId;
    private Integer universityGrade;
    private Integer attempt;
    private Integer assessmentType;
    private String assessmentDate;
}
