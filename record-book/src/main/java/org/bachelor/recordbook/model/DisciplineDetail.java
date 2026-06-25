package org.bachelor.recordbook.model;

import lombok.Data;

import java.util.List;

@Data
public class DisciplineDetail {
    private Long externalId;
    private String name;
    private String academicYear;
    private Integer semester;
    private Integer ectsCredits;
    private Integer totalHours;
    private List<StudentGrade> grades;
}
