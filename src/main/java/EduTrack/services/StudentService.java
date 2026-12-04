package EduTrack.services;

import EduTrack.course.entity.Student;

import java.util.List;

public interface StudentService {

    Student createStudent(Long courseId, Student student);

    List<Student> getStudentsByCourse(Long courseId);

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student student);

    Student patchStudent(Long id, Student student);

    void deleteStudent(Long id);
}
