package EduTrack.services;

import EduTrack.course.entity.Course;

import java.util.List;

public interface CourseService {

    Course createCourse(Course course);

    List<Course> getAllCourses();

    Course getCourseById(Long id);

    Course updateCourse(Long id, Course course);

    Course patchCourse(Long id, Course course);

    void deleteCourse(Long id);
}
