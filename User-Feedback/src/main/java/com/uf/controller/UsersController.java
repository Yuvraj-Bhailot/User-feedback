package com.uf.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uf.dto.FeedbackDto;
import com.uf.dto.UsersDto;
import com.uf.entity.Feedback;
import com.uf.entity.Users;
import com.uf.service.UsersService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UsersController {

	private final UsersService service;
	
	@PostMapping("/register")
	public ResponseEntity<Void> register(@Valid @RequestBody UsersDto userDto){
		return service.register(userDto);
	}
	
	@PostMapping("/login")
	public ResponseEntity<Users> login(@RequestParam String name, @RequestParam String password){
		return service.login(name, password);
	}
	
	@PostMapping("/addFeedback/{userId}")
	public ResponseEntity<Void> addFeedback(@PathVariable Integer userId, @Valid @RequestBody FeedbackDto feedbackDto){
		return service.addFeedback(userId, feedbackDto);
	}
	
	@GetMapping("/fetchUserFeedback/{userId}")
	public ResponseEntity<List<Feedback>> fetchAllFeedbackByUser(@PathVariable Integer userId){
		return service.fetchAllFeedbackByUser(userId);
	}

	
}
