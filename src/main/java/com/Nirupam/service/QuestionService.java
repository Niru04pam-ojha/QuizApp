package com.Nirupam.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Nirupam.Dao.QuestionDao;
import com.Nirupam.util.Question;

@Service
public class QuestionService {
	
	@Autowired
	private QuestionDao questiondao;
	
	public  ResponseEntity<List<Question>> getAllQuestion(){
		try {
		return new ResponseEntity<>(questiondao.findAll(),HttpStatus.OK);
		}catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		}
	}
	
	public ResponseEntity<List<Question>> getQuestionByCategory(String category){
		try {
		return new ResponseEntity<>(questiondao.findByCategory(category),HttpStatus.OK);
		}catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
			
		}
	}
	
	public ResponseEntity<String> sendQuestion(Question question) {
		try {
		questiondao.save(question);
		return new ResponseEntity<>("Success",HttpStatus.OK);
		}catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>("Try Again",HttpStatus.BAD_REQUEST);
		}
	}
	
	public ResponseEntity<String> deleteQuestion(Integer id){
		try {
			questiondao.deleteById(id);
			return new ResponseEntity<>("Deleted Successfully",HttpStatus.OK);
			}catch(Exception e) {
				e.printStackTrace();
				return new ResponseEntity<>("Try Again",HttpStatus.BAD_REQUEST);
			}
	}
	
	public boolean updateQuestion(Integer id, Question updatedQuestion) {
	    Optional<Question> existingQuestionOpt = questiondao.findById(id);
	    if (existingQuestionOpt.isPresent()) {
	        Question existingQuestion = existingQuestionOpt.get();
	        
	       
	        existingQuestion.setCategory(updatedQuestion.getCategory());
	        existingQuestion.setDifficultylevel(updatedQuestion.getDifficultylevel());
	        existingQuestion.setQuestiontitle(updatedQuestion.getQuestiontitle());
	        existingQuestion.setOption1(updatedQuestion.getOption1());
	        existingQuestion.setOption2(updatedQuestion.getOption2());
	        existingQuestion.setOption3(updatedQuestion.getOption3());
	        existingQuestion.setOption4(updatedQuestion.getOption4());
	        existingQuestion.setRightanswer(updatedQuestion.getRightanswer());
	      
	        
	        questiondao.save(existingQuestion);
	        return true;
	    }
	    return false;
	}


}
