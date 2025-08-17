package com.Nirupam.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Nirupam.Dao.QuestionDao;
import com.Nirupam.Dao.QuizDao;
import com.Nirupam.binding.QuizResult;
import com.Nirupam.binding.QuizSubmission;
import com.Nirupam.binding.WrongQuestions;
import com.Nirupam.util.Question;
import com.Nirupam.util.Quiz;



@Service
public class QuizService {
	
	@Autowired
	private QuizDao quizdao;
	
	@Autowired
	private QuestionDao questiondao;

	public void createQuiz(String category, String title) {
		List<Question> Questions=questiondao.findRandomQuestionsByCategory(category);
		
		Quiz q=new Quiz();
		q.setTitle(title);
		q.setQuestions(Questions);
		
		quizdao.save(q);
		
		
		
	}

	public List<Question> seeQuestions(String title) {
		 List<Quiz> quiz = quizdao.findByTitle(title);
		  if (!quiz.isEmpty()) {
		        return quiz.get(0).getQuestions(); // ✅ safely get first quiz’s questions
		    } else {
		        return new ArrayList<>(); // or throw an exception / return null if needed
		    }
	
	}
	
	public QuizResult calculateScore(QuizSubmission quizSubmission) {
		int score=0;
		
		List<WrongQuestions> wrongQuestions=new ArrayList<>();
		List<Integer> questionIds=quizSubmission.getQuestionIds();
		List<String> answers=quizSubmission.getAnswers();
		
		for(int i=0;i<questionIds.size();i++) {
			Question question = questiondao.findById(questionIds.get(i)).orElse(null);
			if(question !=null && question.getRightanswer().equals(answers.get(i))) {
				score++;
			}else {
				wrongQuestions.add(new WrongQuestions(question.getQuestiontitle(),answers.get(i),question.getRightanswer()));
			}
		}
		return new QuizResult(score,questionIds.size(),wrongQuestions);
	}

}
