package btvn.ex2.controller;

import btvn.ex2.model.Course;
import btvn.ex2.service.CourseService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private static final Logger logger =
            LoggerFactory.getLogger(CourseController.class);

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAllCourses() {

        logger.info("GET request: /api/courses");

        try {

            return ResponseEntity.ok(
                    courseService.getAllCourses()
            );

        } catch (RuntimeException e) {

            logger.error("Lỗi khi lấy danh sách course", e);

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());
        }
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(
            @PathVariable Long id
    ) {

        logger.info("GET request: /api/courses/{}", id);

        try {

            return ResponseEntity.ok(
                    courseService.getCourseById(id)
            );

        } catch (RuntimeException e) {

            logger.error(
                    "Lỗi khi lấy course với id = {}",
                    id,
                    e
            );

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // CREATE
    @PostMapping
    public ResponseEntity<?> createCourse(
            @RequestBody Course course
    ) {

        logger.info("POST request: /api/courses");

        try {

            return new ResponseEntity<>(
                    courseService.createCourse(course),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException e) {

            logger.error("Lỗi khi tạo course", e);

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course
    ) {

        logger.info("PUT request: /api/courses/{}", id);

        try {

            return ResponseEntity.ok(
                    courseService.updateCourse(id, course)
            );

        } catch (RuntimeException e) {

            logger.error(
                    "Lỗi khi cập nhật course id = {}",
                    id,
                    e
            );

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(
            @PathVariable Long id
    ) {

        logger.info("DELETE request: /api/courses/{}", id);

        try {

            courseService.deleteCourse(id);

            return ResponseEntity.noContent().build();

        } catch (RuntimeException e) {

            logger.error(
                    "Lỗi khi xóa course id = {}",
                    id,
                    e
            );

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
}