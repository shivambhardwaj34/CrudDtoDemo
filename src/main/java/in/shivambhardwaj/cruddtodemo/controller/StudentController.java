package in.shivambhardwaj.cruddtodemo.controller;

import in.shivambhardwaj.cruddtodemo.dto.StudentRequestDto;
import in.shivambhardwaj.cruddtodemo.dto.StudentResponseDto;
import in.shivambhardwaj.cruddtodemo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @PostMapping
    public StudentResponseDto create(@RequestBody StudentRequestDto dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<StudentResponseDto> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public StudentResponseDto updateStudent(@PathVariable Long id,
                                            @RequestBody StudentRequestDto dto) {
        return service.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}