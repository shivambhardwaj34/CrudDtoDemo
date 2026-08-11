package in.shivambhardwaj.cruddtodemo.service;

import in.shivambhardwaj.cruddtodemo.dto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.entity.Student;
import in.shivambhardwaj.cruddtodemo.mapper.StudentMapper;
import in.shivambhardwaj.cruddtodemo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    @Override
    public StudentResponseDto create(StudentRequestDto dto) {

        Student student = mapper.toEntity(dto);

        Student savedStudent = repository.save(student);

        return mapper.toResponseDto(savedStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {

        List<Student> students = repository.findAll();

        return mapper.toResponseDtoList(students);
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student Not Found With Id : " + id));

        return mapper.toResponseDto(student);
    }

    @Override
    public StudentResponseDto updateStudent(Long id, StudentRequestDto dto) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student Not Found With Id : " + id));

        mapper.updateEntity(existingStudent, dto);

        Student updatedStudent = repository.save(existingStudent);

        return mapper.toResponseDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student Not Found With Id : " + id));

        repository.delete(student);
    }
}