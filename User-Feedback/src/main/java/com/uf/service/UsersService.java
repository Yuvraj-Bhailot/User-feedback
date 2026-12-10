package com.uf.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.uf.dto.UsersDto;
import com.uf.entity.Feedback;
import com.uf.entity.Users;
import com.uf.dto.FeedbackDto;

public interface UsersService {

	public ResponseEntity<Void> register(UsersDto userDto);

	public ResponseEntity<Users> login(String name, String password);

	public ResponseEntity<Void> addFeedback(Integer userId, FeedbackDto feedbackDto);

	public ResponseEntity<List<Feedback>> fetchAllFeedbackByUser(Integer userId);
}
