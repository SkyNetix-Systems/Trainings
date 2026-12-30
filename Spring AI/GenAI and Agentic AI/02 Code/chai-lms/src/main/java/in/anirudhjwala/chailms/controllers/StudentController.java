package in.anirudhjwala.chailms.controllers;

import in.anirudhjwala.chailms.dtos.StudentDTO;
import in.anirudhjwala.chailms.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "/students")
public class StudentController {
    private final StudentService studentService;

    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{studentId}")
    public StudentDTO getStudentById(
            @PathVariable Long studentId
    ) {
        return studentService.getStudentById(studentId);
    }

    @GetMapping
    public List<StudentDTO> getStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentDTO createStudent(
            @RequestBody @Valid StudentDTO student
    ) {
        return studentService.createStudent(student);
    }

    @PutMapping("/{studentId}")
    public StudentDTO updateStudentById(
            @PathVariable Long studentId,
            @RequestBody @Valid StudentDTO student
    ) {
        return studentService.updateStudentById(student, studentId);
    }

    @PatchMapping("/{studentId}")
    public StudentDTO partialUpdateStudentById(
            @PathVariable Long studentId,
            @RequestBody Map<String, Object> studentUpdates
    ) {
        return studentService.partialUpdateStudentById(studentUpdates, studentId);
    }

    @DeleteMapping("/{studentId}")
    public boolean deleteStudentById(
            @PathVariable Long studentId
    ) {
        return studentService.deleteStudentById(studentId);
    }
}
