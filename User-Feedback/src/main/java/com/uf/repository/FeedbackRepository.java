package com.uf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uf.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer>{

}
