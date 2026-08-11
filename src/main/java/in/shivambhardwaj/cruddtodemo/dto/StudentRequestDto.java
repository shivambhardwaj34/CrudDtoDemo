package in.shivambhardwaj.cruddtodemo.dto;

import lombok.Data;

@Data
public class StudentRequestDto {

    private String firstName;
    private String lastName;
    private Integer age;
    private String gender;
    private String email;
    private String phone;
    private String course;
    private Double percentage;
    private String address;

}