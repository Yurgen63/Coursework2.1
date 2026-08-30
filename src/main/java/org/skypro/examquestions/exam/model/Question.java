package org.skypro.examquestions.exam.model;

import java.util.Objects;

public class Question {

    private final String question;
    private final String answer;

    public Question(String questions, String answer) {
        this.question = questions;
        this.answer = answer;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Question questions1 = (Question) o;
        return Objects.equals(question, questions1.question) && Objects.equals(answer, questions1.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }

    @Override
    public String toString() {
        return "Questions{" +
                "question='" + question + '\'' +
                ", answer='" + answer + '\'' +
                '}';
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }
}
