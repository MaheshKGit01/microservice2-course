package com.elms.course.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.elms.course.dto.CourseRequestDto;
import com.elms.course.dto.CourseResponseDto;
import com.elms.course.service.CourseService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/course")
public class CourseController {
	
	private final CourseService courseService;
	
	public CourseController(CourseService courseService) {
		this.courseService = courseService;
	}
	
	@GetMapping("all")
	public ResponseEntity<List<CourseResponseDto>> getAllCourses() {
		List<CourseResponseDto> courses = courseService.getAllCourses();
		return ResponseEntity.ok(courses);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id) {
		CourseResponseDto course = courseService.getCourseById(id);
		return ResponseEntity.ok(course);
	}
	
	@PostMapping("")
	public ResponseEntity<CourseResponseDto> createCourse(@Valid @RequestBody CourseRequestDto courseDto) {
		CourseResponseDto course = courseService.createCourse(courseDto);
		return ResponseEntity.ok(course);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CourseResponseDto> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequestDto courseDto) {
		CourseResponseDto course = courseService.updateCourse(id, courseDto);
		return ResponseEntity.ok(course);
	}
	
}
