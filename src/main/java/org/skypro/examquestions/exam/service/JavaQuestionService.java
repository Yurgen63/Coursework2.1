package org.skypro.examquestions.exam.service;

import org.skypro.examquestions.exam.model.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    public JavaQuestionService() {
        initializeQuestions();
    }

    private void initializeQuestions() {
        add("Как соединяются проводники в цепи?", "Последовательно и параллельно");
        add("Что гласит закон Ома для участка цепи?", "Сила тока прямо пропорциональна напряжению и обратно пропорциональна сопротивлению");
        add("Что такое материальная точка?", "Тело, размерами которого в данных условиях можно пренебречь");
        add("Что такое импульс тела?", "Физическая величина, равная произведению массы тела на его скорость ");
        add("Что такое частота колебаний?", "Число полных колебаний в единицу времени");
        add("Что создает магнитное поле вокруг себя?", "Движущиеся электрические заряды, постоянные магниты и переменное электрическое поле");
    }

    @Override
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question add(Question question) {
        questions.add(question);
        return question;
    }

    @Override
    public Question remove(String question, String answer) {
        Question questionToRemove = new Question(question, answer);
        if (questions.remove(questionToRemove)) {
            return questionToRemove;
        }
        throw new IllegalArgumentException("Вопрос не найден: " + question);
    }

    @Override
    public Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        }
        throw new IllegalArgumentException("Вопрос не найден: " + question);
    }

    @Override
    public Collection<Question> getAll() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new IllegalStateException("Нет доступных вопросов");
        }

        List<Question> questionList = new ArrayList<>(questions);
        int randomIndex = random.nextInt(questions.size());
        return questionList.get(randomIndex);
    }
}
