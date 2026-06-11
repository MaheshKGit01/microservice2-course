package com.elms.course.exception;

public class CourseNotFoundException extends RuntimeException {
	
	public CourseNotFoundException(String str) {
		super(str);
	}
}
