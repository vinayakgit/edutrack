package EduTrack.controllers;

import EduTrack.course.entity.Student;
import EduTrack.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class StudentController {

    @Autowired
    private StudentService studentService;



    @PostMapping("/courses/{courseId}/students")
    public ResponseEntity<Student> createStudent(
            @PathVariable Long courseId,
            @RequestBody Student student) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(courseId, student));
    }

    @GetMapping("/courses/{courseId}/students")
    public ResponseEntity<List<Student>> getStudents(
            @PathVariable Long courseId) {

        return ResponseEntity.ok(
                studentService.getStudentsByCourse(courseId));
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, student));
    }

    @PatchMapping("/students/{id}")
    public ResponseEntity<Student> patchStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        return ResponseEntity.ok(
                studentService.patchStudent(id, student));
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
