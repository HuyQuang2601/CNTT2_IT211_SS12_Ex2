package btvn.ex2.service;

import btvn.ex2.exception.ResourceNotFoundException;
import btvn.ex2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();

    private Long currentId = 1L;

    // GET ALL
    public List<Course> getAllCourses() {
        return courses;
    }

    // GET BY ID
    public Course getCourseById(Long id) {

        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {

                    logger.warn("Không tìm thấy course với id = {}", id);

                    return new ResourceNotFoundException(
                            "Course not found with id = " + id
                    );
                });
    }

    // CREATE
    public Course createCourse(Course course) {

        course.setId(currentId++);

        courses.add(course);

        logger.info(
                "Tạo mới course thành công: {}",
                course.getCourseName()
        );

        return course;
    }

    // UPDATE
    public Course updateCourse(Long id, Course updatedCourse) {

        Course existingCourse = getCourseById(id);

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setInstructor(updatedCourse.getInstructor());
        existingCourse.setDurationHours(updatedCourse.getDurationHours());
        existingCourse.setFee(updatedCourse.getFee());

        logger.info(
                "Cập nhật course thành công với id = {}",
                id
        );

        return existingCourse;
    }

    // DELETE
    public void deleteCourse(Long id) {

        Course course = getCourseById(id);

        courses.remove(course);

        logger.info(
                "Xóa course thành công với id = {}",
                id
        );
    }
}