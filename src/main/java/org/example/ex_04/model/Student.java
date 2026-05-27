package org.example.ex_04.model;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Student {

    private Long id;
    private String studentCode;
    private String fullName;
    private String major;
    private Double gpa;

}
