package com.app.quiz_application.service;

import com.app.quiz_application.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuestionsService {

    // HashMap ID: Value
    private final Map<Long, Question> questionStorage = new HashMap<>();
    private Long currentId = 1L; // Contador para simular autoincremento

    // Devuelve una lista con todas las preguntas
    public List<Question> loadQuizzes() {
        return new ArrayList<>(questionStorage.values());
    }
    
    // Añade una nueva pregunta a la colección
    public void addQuiz(Question question) {
        if (question.getId() == null) { // Si el ID viene vacío
            question.setId(currentId++); 
        }
        questionStorage.put(question.getId(), question);
    }

    // editQuiz: Actualiza una pregunta existente
    public void editQuiz(Question question) {
        if (questionStorage.containsKey(question.getId())) {
            questionStorage.put(question.getId(), question);
        }
    }

    public Question getQuestionById(Long id) {
        return questionStorage.get(id);
    }

    // deleteQuiz: Elimina una pregunta por su ID
    public void deleteQuiz(Long id) {
        questionStorage.remove(id);
    }
}