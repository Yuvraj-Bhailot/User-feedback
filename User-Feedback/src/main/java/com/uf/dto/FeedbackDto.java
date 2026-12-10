package com.uf.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FeedbackDto {

	private Integer id;
	@NotBlank
	@NotNull
	private String feedback;
	private LocalDateTime createAt;

}
