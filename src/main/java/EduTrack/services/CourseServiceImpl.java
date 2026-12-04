package EduTrack.services;

import EduTrack.course.entity.Course;
import EduTrack.repositories.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {


    @Autowired
    private CourseRepository courseRepository;


    @Override
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Course not found with id: " + id));
    }

    @Override
    public Course updateCourse(Long id, Course course) {

        Course existingCourse = getCourseById(id);

        existingCourse.setTitle(course.getTitle());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setDuration(course.getDuration());
        existingCourse.setInstructor(course.getInstructor());

        return courseRepository.save(existingCourse);
    }

    @Override
    public Course patchCourse(Long id, Course course) {

        Course existingCourse = getCourseById(id);

        if (course.getTitle() != null) {
            existingCourse.setTitle(course.getTitle());
        }

        if (course.getDescription() != null) {
            existingCourse.setDescription(course.getDescription());
        }

        if (course.getInstructor() != null) {
            existingCourse.setInstructor(course.getInstructor());
        }

        if (course.getDuration() > 0) {
            existingCourse.setDuration(course.getDuration());
        }

        return courseRepository.save(existingCourse);
    }

    @Override
    public void deleteCourse(Long id) {

        Course existingCourse = getCourseById(id);

        courseRepository.delete(existingCourse);
    }
}
