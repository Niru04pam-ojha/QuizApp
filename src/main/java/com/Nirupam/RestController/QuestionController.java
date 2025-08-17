package com.Nirupam.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Nirupam.service.QuestionService;
import com.Nirupam.util.Question;

@RestController
public class QuestionController {
	
	@Autowired
	private QuestionService questionservice;
	
	@GetMapping("/allquestions")
	public ResponseEntity<List<Question>> getAllQuestion() {
		return questionservice.getAllQuestion() ;
	}
	
	@GetMapping("/category/{category}")
	public  ResponseEntity<List<Question>> getQuestionByCategory(@PathVariable String category){
		return questionservice.getQuestionByCategory(category);
	}
	
	@PostMapping(value="/addquestion",
			produces= {"application/json","application/xml"},
			consumes={"application/json","application/xml"})
	public ResponseEntity<String> sendQuestion(@RequestBody Question question) {
		
		return questionservice.sendQuestion(question);
		
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteQuestion(@PathVariable Integer id){
		
		return questionservice.deleteQuestion(id);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateQuestion(@PathVariable Integer id, @RequestBody Question updatedQuestion) {
	    boolean updated = questionservice.updateQuestion(id, updatedQuestion);
	    if (updated) {
	        return ResponseEntity.ok("Question updated successfully.");
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                             .body("Question with ID " + id + " not found.");
	    }
	}

	
	
	

}
