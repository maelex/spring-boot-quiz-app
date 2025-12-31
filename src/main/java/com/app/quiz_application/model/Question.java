package com.app.quiz_application.model;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Question {
    // question attributes
    private Long id;

    @Size(min=6, message="La pregunta es muy corta")
    @NotBlank(message = "Ingresa una pregunta")
    private String questionText;

    private List<String> options;

    @NotBlank(message = "Define la respuesta correcta")
    private String correctAnswer;
    
    public Question() {
    }

    public Question(Long Id, String questionText, List<String> options, String correctAnswer) {
        this.id = Id;
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long Id) {
        this.id = Id;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public List<String> getOptions() {
        return options;
    }

    public void setOptions(List<String> options) {
        this.options = options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    // toString
    @Override
    public String toString() {
        return "Question [questionText=" + questionText + ", options=" + options + "]";
    }

}
