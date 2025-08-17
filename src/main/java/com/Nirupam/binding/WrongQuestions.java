package com.Nirupam.binding;

public class WrongQuestions {
	
	private String questionTitle;
	private String yourAnswer;
	private String rightAnswer;
	public String getQuestionTitle() {
		return questionTitle;
	}
	public void setQuestionTitle(String questionTitle) {
		this.questionTitle = questionTitle;
	}
	public String getYourAnswer() {
		return yourAnswer;
	}
	public void setYourAnswer(String yourAnswer) {
		this.yourAnswer = yourAnswer;
	}
	public String getRightAnswer() {
		return rightAnswer;
	}
	public void setRightAnswer(String rightAnswer) {
		this.rightAnswer = rightAnswer;
	}
	/**
	 * @param questionTitle
	 * @param yourAnswer
	 * @param rightAnswer
	 */
	public WrongQuestions(String questionTitle, String yourAnswer, String rightAnswer) {
		super();
		this.questionTitle = questionTitle;
		this.yourAnswer = yourAnswer;
		this.rightAnswer = rightAnswer;
	}
	
	

}
