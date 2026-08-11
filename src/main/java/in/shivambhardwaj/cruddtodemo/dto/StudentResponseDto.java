package in.shivambhardwaj.cruddtodemo.dto;

import lombok.Data;

@Data
public class StudentResponseDto {

    private String firstName;
    private String lastName;
    private Integer age;
    private String gender;
    private String course;
    private Double percentage;

}