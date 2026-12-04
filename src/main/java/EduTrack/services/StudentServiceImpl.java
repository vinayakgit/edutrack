package EduTrack.services;

import EduTrack.course.entity.Course;
import EduTrack.course.entity.Student;
import EduTrack.repositories.CourseRepository;
import EduTrack.repositories.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;


    @Override
    public Student createStudent(Long courseId, Student student) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id : " + courseId));

        student.setCourse(course);

        return studentRepository.save(student);
    }

    @Override
    public List<Student> getStudentsByCourse(Long courseId) {

        courseRepository.findById(courseId)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id : " + courseId));

        return studentRepository.findByCourseId(courseId);
    }

    @Override
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with id : " + id));
    }

    @Override
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setPhone(student.getPhone());
        existingStudent.setDescription(student.getDescription());
        existingStudent.setStatus(student.getStatus());
        existingStudent.setEnrolledOn(student.getEnrolledOn());

        return studentRepository.save(existingStudent);
    }

    @Override
    public Student patchStudent(Long id, Student student) {

        Student existingStudent = getStudentById(id);

        if (student.getName() != null) {
            existingStudent.setName(student.getName());
        }

        if (student.getEmail() != null) {
            existingStudent.setEmail(student.getEmail());
        }

        if (student.getPhone() != null) {
            existingStudent.setPhone(student.getPhone());
        }

        if (student.getDescription() != null) {
            existingStudent.setDescription(student.getDescription());
        }

        if (student.getStatus() != null) {
            existingStudent.setStatus(student.getStatus());
        }

        if (student.getEnrolledOn() != null) {
            existingStudent.setEnrolledOn(student.getEnrolledOn());
        }

        return studentRepository.save(existingStudent);
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }
}
