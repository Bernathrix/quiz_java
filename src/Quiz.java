import java.util.ArrayList;
import java.util.List;

final class Quiz {
    record Question(String text, List<String> options, int correctAnswer) {
        boolean isCorrect(int answer) {
            return answer == correctAnswer;
        }

        String correctOption() {
            return options.get(correctAnswer - 1);
        }
    }

    private final String topic;
    private final List<Question> questions;
    private final List<Question> mistakes = new ArrayList<>();
    private int answered;

    Quiz(String topic, List<Question> questions) {
        this.topic = topic;
        this.questions = List.copyOf(questions);
    }

    String topic() {
        return topic;
    }

    boolean hasNextQuestion() {
        return answered < questions.size();
    }

    Question currentQuestion() {
        return questions.get(answered);
    }

    boolean answer(int option) {
        Question question = currentQuestion();
        if (option < 1 || option > question.options().size()) {
            throw new IllegalArgumentException("Такого варианта ответа нет.");
        }
        boolean correct = question.isCorrect(option);
        if (!correct) {
            mistakes.add(question);
        }
        answered++;
        return correct;
    }

    int answeredCount() {
        return answered;
    }

    int score() {
        return answered - mistakes.size();
    }

    List<Question> mistakes() {
        return List.copyOf(mistakes);
    }
}
