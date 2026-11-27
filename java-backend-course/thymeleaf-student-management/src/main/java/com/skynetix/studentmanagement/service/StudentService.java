package com.skynetix.studentmanagement.service;

import com.skynetix.studentmanagement.entity.Student;
import com.skynetix.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Student update(Long id, Student formStudent) {
        Student existing = findById(id);
        existing.setFirstName(formStudent.getFirstName());
        existing.setLastName(formStudent.getLastName());
        existing.setEmail(formStudent.getEmail());
        return repository.save(existing);
    }

    public void deleteById(Long id) {
        Student existing = findById(id);
        repository.delete(existing);
    }
}
