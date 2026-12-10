package com.uf.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.uf.dto.FeedbackDto;
import com.uf.entity.Feedback;
import com.uf.service.FeedbackService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class FeedbackController {

	private final FeedbackService service;
	
	@PatchMapping("/updatefeedback")
	public ResponseEntity<Void> updateFeedback(@RequestBody FeedbackDto feedbackDto){
		return service.updateFeedback(feedbackDto);
	}
	
	@DeleteMapping("/deleteFeedback")
	public ResponseEntity<Void> deleteFeedback(@RequestParam Integer userId, @RequestParam Integer feedbackId){
		return service.deleteFeedback(userId, feedbackId);
	}
	
	@GetMapping("/fetchFeedbackById/{feedbackId}")
	public ResponseEntity<Feedback> fetchFeedbackById(@PathVariable Integer feedbackId){
		return service.fetchFeedbackById(feedbackId);
	}
	
	@GetMapping("/fetchAllFeedback")
	public ResponseEntity<List<Feedback>> fetchAllFeedback(){
		return service.fetchAllFeedback();
	}
	
}
