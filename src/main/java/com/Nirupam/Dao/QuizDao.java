package com.Nirupam.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Nirupam.util.Quiz;

public interface QuizDao extends JpaRepository<Quiz,Integer>{
  public List<Quiz> findByTitle(String title);
}
