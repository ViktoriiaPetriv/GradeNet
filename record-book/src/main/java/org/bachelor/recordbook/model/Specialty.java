package org.bachelor.recordbook.model;

import lombok.Data;

@Data
public class Specialty {
    private Long externalId;
    private String name;
    private String code;
    private String degree;
    private Integer graduationYear;
    private String studyForm;
}
