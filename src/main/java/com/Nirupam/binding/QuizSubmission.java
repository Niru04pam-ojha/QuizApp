package com.Nirupam.binding;

import java.util.List;

public class QuizSubmission {
	
	private List<Integer> questionIds;
	private List<String>  answers;
	public List<Integer> getQuestionIds() {
		return questionIds;
	}
	public void setQuestionIds(List<Integer> questionIds) {
		this.questionIds = questionIds;
	}
	public List<String> getAnswers() {
		return answers;
	}
	public void setAnswers(List<String> answers) {
		this.answers = answers;
	}
	public QuizSubmission() {
		super();
		// TODO Auto-generated constructor stub
	}
	public QuizSubmission(List<Integer> questionIds, List<String> answers) {
		super();
		this.questionIds = questionIds;
		this.answers = answers;
	}
	@Override
	public String toString() {
		return "QuizSubmission [questionIds=" + questionIds + ", answers=" + answers + "]";
	}
	
	

}
