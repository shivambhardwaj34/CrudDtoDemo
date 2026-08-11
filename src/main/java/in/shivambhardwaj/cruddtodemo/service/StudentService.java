package in.shivambhardwaj.cruddtodemo.service;

import in.shivambhardwaj.cruddtodemo.dto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.StudentResponseDto;

import java.util.List;

public interface StudentService {

    StudentResponseDto create(StudentRequestDto dto);

    List<StudentResponseDto> getAllStudents();

    StudentResponseDto getStudentById(Long id);

    StudentResponseDto updateStudent(Long id, StudentRequestDto dto);

    void deleteStudent(Long id);

}