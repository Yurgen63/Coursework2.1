package org.skypro.examquestions.exam.service;

import org.skypro.examquestions.exam.model.Question;

import java.util.Collection;

public interface ExaminerService {

    Collection<Question> getQuestions(int amount);
}
