package org.bachelor.recordbook.model;

import lombok.Data;

@Data
public class Student {
    private Long externalId;
    private String firstName;
    private String lastName;
    private String patronymic;
    private String birth;
    private String email;
    private String regStartDate;
}
