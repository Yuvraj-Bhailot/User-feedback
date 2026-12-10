package com.uf.util;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.uf.dto.FeedbackDto;
import com.uf.dto.UsersDto;
import com.uf.entity.Feedback;
import com.uf.entity.Users;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EntityMapper {

	private final ModelMapper mapper;
	
	public Users convertUserDtoToEntity(UsersDto usersDto) {
		return mapper.map(usersDto, Users.class);
	}
	
	public Feedback convertFeedbackDtoToEntity(FeedbackDto feedbackDto) {
		return mapper.map(feedbackDto, Feedback.class);
	}	
	
}
