package org.skypro.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.examquestions.exam.model.Question;
import org.skypro.examquestions.exam.service.JavaQuestionService;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private JavaQuestionService questionService;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
        questionService.getAll().clear();
    }

    @Test
    void add_shouldAddQuestion() {

        Question result = questionService.add("Тестовый вопрос?", "Тестовый ответ");

        assertNotNull(result);
        assertEquals("Тестовый вопрос?", result.getQuestion());
        assertEquals("Тестовый ответ", result.getAnswer());
        assertEquals(1, questionService.getAll().size());
    }

    @Test
    void add_shouldNotAddDuplicate() {
        questionService.add("Вопрос", "Ответ");

        questionService.add("Вопрос", "Ответ");

        assertEquals(1, questionService.getAll().size());
    }

    @Test
    void remove_shouldRemoveQuestion() {

        questionService.add("Вопрос", "Ответ");
        assertEquals(1, questionService.getAll().size());

        Question removed = questionService.remove("Вопрос", "Ответ");

        assertNotNull(removed);
        assertEquals("Вопрос", removed.getQuestion());
        assertEquals("Ответ", removed.getAnswer());
        assertEquals(0, questionService.getAll().size());
    }

    @Test
    void remove_shouldThrowException_whenQuestionNotFound() {

        assertThrows(IllegalArgumentException.class, () -> {
            questionService.remove("Несуществующий", "Ответ");
        });
    }

    @Test
    void getAll_shouldReturnAllQuestions() {

        questionService.add("Вопрос 1", "Ответ 1");
        questionService.add("Вопрос 2", "Ответ 2");

        Collection<Question> all = questionService.getAll();

        assertEquals(2, all.size());
    }

    @Test
    void getRandomQuestion_shouldReturnRandomQuestion() {

        questionService.add("Вопрос 1", "Ответ 1");
        questionService.add("Вопрос 2", "Ответ 2");
        questionService.add("Вопрос 3", "Ответ 3");

        Question random1 = questionService.getRandomQuestion();
        Question random2 = questionService.getRandomQuestion();

        assertNotNull(random1);
        assertNotNull(random2);
    }

    @Test
    void getRandomQuestion_shouldThrowException_whenNoQuestions() {

        assertThrows(IllegalStateException.class, () -> {
            questionService.getRandomQuestion();
        });
    }
}