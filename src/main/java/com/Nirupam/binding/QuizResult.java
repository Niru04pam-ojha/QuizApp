package com.Nirupam.binding;

import java.util.List;



public class QuizResult {
	private Integer score;
	private Integer total;
	private List<WrongQuestions> wrongQuestions;
	
	
	public Integer getTotal() {
		return total;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}

	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public List<WrongQuestions> getWrongQuestions() {
		return wrongQuestions;
	}
	public void setWrongQuestions(List<WrongQuestions> wrongQuestions) {
		this.wrongQuestions = wrongQuestions;
	}
	/**
	 * @param score
	 * @param total
	 * @param wrongQuestions
	 */
	public QuizResult(Integer score, Integer total, List<WrongQuestions> wrongQuestions) {
		super();
		this.score = score;
		this.total = total;
		this.wrongQuestions = wrongQuestions;
	}
	
	
	
	
	
	
	
	
	

}
