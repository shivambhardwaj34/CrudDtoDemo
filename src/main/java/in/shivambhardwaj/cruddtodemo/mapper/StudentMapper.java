package in.shivambhardwaj.cruddtodemo.mapper;

import in.shivambhardwaj.cruddtodemo.dto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Student;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentMapper {

    // Request DTO -> Entity
    public Student toEntity(StudentRequestDto dto) {

        Student student = new Student();

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        student.setCourse(dto.getCourse());
        student.setPercentage(dto.getPercentage());
        student.setAddress(dto.getAddress());

        return student;
    }

    // Entity -> Response DTO
    public StudentResponseDto toResponseDto(Student student) {

        StudentResponseDto dto = new StudentResponseDto();

        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setAge(student.getAge());
        dto.setGender(student.getGender());
        dto.setCourse(student.getCourse());
        dto.setPercentage(student.getPercentage());

        return dto;
    }

    // Entity List -> Response DTO List
    public List<StudentResponseDto> toResponseDtoList(List<Student> students) {

        return students.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    // Update Existing Entity
    public void updateEntity(Student student, StudentRequestDto dto) {

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        student.setCourse(dto.getCourse());
        student.setPercentage(dto.getPercentage());
        student.setAddress(dto.getAddress());
    }
}