package com.elms.course.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.elms.course.dto.CourseRequestDto;
import com.elms.course.dto.CourseResponseDto;
import com.elms.course.entity.Course;
import com.elms.course.exception.CourseNotFoundException;
import com.elms.course.repository.CourseRepository;

@Service
public class CourseService {
	
	private final CourseRepository courseRepository;
	
	public CourseService(CourseRepository courseRepository) {
		this.courseRepository = courseRepository;
	}
	
	public CourseResponseDto createCourse(CourseRequestDto courseDto) {
		Course course = Course.builder()
				.courseName(courseDto.getCourseName())
				.courseCode(courseDto.getCourseCode())
				.description(courseDto.getDescription())
				.durationInHours(courseDto.getDurationInHours())
				.price(courseDto.getPrice())
				.category(courseDto.getCategory())
				.active(courseDto.getActive())
				.build();
		Course savedCourse = courseRepository.save(course);
		return mapToResponse(savedCourse);
	}
	
	public CourseResponseDto getCourseById(Long id) {
		Course course = courseRepository.findById(id)
				.orElseThrow(() -> new CourseNotFoundException ("Course not found with id: "+id));
		return mapToResponse(course);
	}
	
	public List<CourseResponseDto> getAllCourses() {
		return courseRepository.findAll().stream()
				.map(this::mapToResponse)
				.toList();
	}
	
	public CourseResponseDto updateCourse(Long id, CourseRequestDto courseDto) {
		Course course = courseRepository.findById(id)
				.orElseThrow(() -> new CourseNotFoundException("Course with given id is not available: "+id));
		
		course.setCourseName(courseDto.getCourseName());
		course.setCourseCode(course.getCourseCode());
		course.setDescription(course.getDescription());
		course.setDurationInHours(course.getDurationInHours());
		course.setPrice(course.getPrice());
		course.setCategory(course.getCategory());
		course.setActive(course.getActive());
		
		Course updatedCourse =  courseRepository.save(course);
		return mapToResponse(updatedCourse);
	}
	
	public CourseResponseDto mapToResponse(Course course) {
		return CourseResponseDto.builder()
				.id(course.getId())
				.courseName(course.getCourseName())
				.courseCode(course.getCourseCode())
				.description(course.getDescription())
				.durationInHours(course.getDurationInHours())
				.price(course.getPrice())
				.category(course.getCategory())
				.active(course.getActive())
				.build();
	}
}
