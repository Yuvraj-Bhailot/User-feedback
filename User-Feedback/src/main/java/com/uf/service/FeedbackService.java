package com.uf.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.uf.dto.FeedbackDto;
import com.uf.entity.Feedback;

public interface FeedbackService {

	public ResponseEntity<Void> updateFeedback(FeedbackDto feedbackDto);
	public ResponseEntity<Void> deleteFeedback(Integer userId, Integer feedbackId);
	public ResponseEntity<Feedback> fetchFeedbackById(Integer feedbackId);
	public ResponseEntity<List<Feedback>> fetchAllFeedback();
	
}
