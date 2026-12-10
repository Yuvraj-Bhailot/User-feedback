package com.uf.dto;

import com.uf.util.UserRole;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsersDto {

	private Integer userId;
	@NotBlank
	@NotNull
	private String name;
	@NotBlank
	@NotNull
	private String password;
	private UserRole role;
	
}
