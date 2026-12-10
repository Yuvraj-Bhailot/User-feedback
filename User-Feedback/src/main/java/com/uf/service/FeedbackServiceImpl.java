package com.uf.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.uf.dto.FeedbackDto;
import com.uf.entity.Feedback;
import com.uf.entity.Users;
import com.uf.repository.FeedbackRepository;
import com.uf.repository.UsersRepository;
import com.uf.util.EntityMapper;
import com.uf.util.UserRole;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService{

	private final EntityMapper mapper;
	private final FeedbackRepository repository;
	private final UsersRepository usersRepository;
	
	@Override
	public ResponseEntity<Void> updateFeedback(FeedbackDto feedbackDto) {
		Feedback updateFeedback = mapper.convertFeedbackDtoToEntity(feedbackDto);
		
		Optional<Feedback> optional = repository.findById(updateFeedback.getId());
		
		if (optional.isPresent()) {
			Feedback feedback = optional.get();
			
			if (updateFeedback!=null && !updateFeedback.getFeedback().isBlank()) {
				feedback.setFeedback(updateFeedback.getFeedback());
			}
			
			repository.save(feedback);
			
			return ResponseEntity.status(HttpStatus.OK).header("message", "feedback updated").build();
			
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("message", "Feedback Not Found").build();
	}

	@Override
	public ResponseEntity<Void> deleteFeedback(Integer userId, Integer feedbackId) {
		Optional<Feedback> optional = repository.findById(feedbackId);
		Optional<Users> optionalUser = usersRepository.findById(userId);
		
		if (optional.isPresent() && optionalUser.isPresent()) {
			Feedback feedback = optional.get();
			Users user = optionalUser.get();
			
			if (user.getRole()==UserRole.ADMIN) {
				repository.delete(feedback);				
				return ResponseEntity.status(HttpStatus.NO_CONTENT).header("message", "Feedback deleted").build();
			}
			return ResponseEntity.status(HttpStatus.FORBIDDEN).header("message", "access denied").build();
			
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("message", "invalid id").build();
	}

	@Override
	public ResponseEntity<Feedback> fetchFeedbackById(Integer feedbackId) {
		Optional<Feedback> optional = repository.findById(feedbackId);
		
		if (optional.isPresent()) {
			Feedback feedback = optional.get();
			
			return ResponseEntity.status(HttpStatus.OK).header("message", "feedback fetch").body(feedback);
		}
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).header("message", "invalid feedback id").build();
	}

	@Override
	public ResponseEntity<List<Feedback>> fetchAllFeedback() {
		List<Feedback> allFeedbacks = repository.findAll();
		return ResponseEntity.status(HttpStatus.OK).header("message", "Fetch all feedbacks").body(allFeedbacks);
	}

}
