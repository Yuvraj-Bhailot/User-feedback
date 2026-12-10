package com.uf.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.uf.dto.FeedbackDto;
import com.uf.dto.UsersDto;
import com.uf.entity.Feedback;
import com.uf.entity.Users;
import com.uf.repository.UsersRepository;
import com.uf.util.EntityMapper;
import com.uf.util.UserRole;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersServiceImpl implements UsersService{
	
	private final EntityMapper mapper;
	private final UsersRepository repository;
	
	@Override
	public ResponseEntity<Void> register(UsersDto userDto) {
		Users user = mapper.convertUserDtoToEntity(userDto);
		
		if (user.getRole()==null) {
			user.setRole(UserRole.USER);
		}
		
		repository.save(user);
		return ResponseEntity.status(HttpStatus.CREATED).header("message", "User register").build();
	}

	@Override
	public ResponseEntity<List<Feedback>> fetchAllFeedbackByUser(Integer userId) {
		Optional<Users> optional = repository.findById(userId);
		
		if (optional.isPresent()) {
			Users user = optional.get();
			List<Feedback> feedbacks = user.getFeedbacks();
			
			return ResponseEntity.status(HttpStatus.OK).header("message", "Data fetch").body(feedbacks);
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("message", "Invalid User").build();
	}

	@Override
	public ResponseEntity<Void> addFeedback(Integer userId, FeedbackDto feedbackDto) {
		Optional<Users> optional = repository.findById(userId);
		
		if (optional.isPresent()) {
			Users user = optional.get();
			
			List<Feedback> feedbacks = user.getFeedbacks();
			
			if (feedbacks==null) {
				feedbacks = new ArrayList<Feedback>();
			}
			
			Feedback feedback = mapper.convertFeedbackDtoToEntity(feedbackDto);
			
			feedback.setCreateAt(LocalDateTime.now());
			
			feedbacks.add(feedback);
			
			user.setFeedbacks(feedbacks);
			
			repository.save(user);
			
			return ResponseEntity.status(HttpStatus.OK).header("message", "feedback added").build();
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("message", "user not found").build();
	}

	@Override
	public ResponseEntity<Users> login(String name, String password) {
		Optional<Users> optional = repository.findByName(name);
		
		if (optional.isPresent()) {
			Users user = optional.get();
			
			if (user.getPassword().equals(password)) {
				return ResponseEntity.status(HttpStatus.OK).header("message", "User login Success").body(user);
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).header("message", "User login fail").build();
		}
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).header("message", "No user found").build();
	}
	
}
