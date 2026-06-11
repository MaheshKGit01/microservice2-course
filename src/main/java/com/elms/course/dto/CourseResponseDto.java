package com.elms.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponseDto {
	
	@NotBlank
	private Long id;
	
	@NotBlank
	private String courseName;
	
	@NotBlank
    private String courseCode;

    private String description;

    private Integer durationInHours;

    private Double price;

    private String category;

    private Boolean active;
    
}
