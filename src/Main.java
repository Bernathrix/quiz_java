import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println("Консольная викторина");
            System.out.println("1. Математика");
            System.out.println("2. География");
            System.out.println("0. Выход");
            Integer topic = readNumber(input, "Выберите тему: ", 0, 2);
            if (topic == null || topic == 0) {
                return;
            }
            play(input, makeQuiz(topic));
        }
    }

    private static Quiz makeQuiz(int topic) {
        if (topic == 1) {
            return new Quiz("Математика", List.of(
                new Quiz.Question("Сколько будет 7 × 8?", List.of("54", "56", "64"), 2),
                new Quiz.Question("Какое из этих чисел простое?", List.of("21", "27", "29"), 3),
                new Quiz.Question("Сколько градусов в прямом угле?", List.of("90", "45", "180"), 1)
            ));
        }
        return new Quiz("География", List.of(
            new Quiz.Question("Какой океан самый большой?", List.of("Индийский", "Тихий", "Атлантический"), 2),
            new Quiz.Question("Столица Италии?", List.of("Милан", "Турин", "Рим"), 3),
            new Quiz.Question("На каком материке находится Кения?", List.of("Африка", "Евразия", "Австралия"), 1)
        ));
    }

    private static void play(Scanner input, Quiz quiz) {
        System.out.println("Тема: " + quiz.topic());
        while (quiz.hasNextQuestion()) {
            Quiz.Question question = quiz.currentQuestion();
            System.out.println("\n" + (quiz.answeredCount() + 1) + ". " + question.text());
            for (int index = 0; index < question.options().size(); index++) {
                System.out.println("  " + (index + 1) + ") " + question.options().get(index));
            }
            Integer answer = readNumber(input, "Ваш ответ (0 — завершить): ", 0, question.options().size());
            if (answer == null || answer == 0) {
                break;
            }
            System.out.println(quiz.answer(answer) ? "Верно!" : "Ответ записан.");
        }

        System.out.printf("%nРезультат: %d из %d отвеченных вопросов.%n", quiz.score(), quiz.answeredCount());
        if (!quiz.mistakes().isEmpty()) {
            System.out.println("Разбор ошибок:");
            for (Quiz.Question question : quiz.mistakes()) {
                System.out.println("- " + question.text() + " Правильный ответ: " + question.correctOption());
            }
        }
    }

    private static Integer readNumber(Scanner input, String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNextLine()) {
                return null;
            }
            try {
                int number = Integer.parseInt(input.nextLine().trim());
                if (number >= minimum && number <= maximum) {
                    return number;
                }
            } catch (NumberFormatException ignored) {
                // Неверный ввод обрабатывается общим сообщением ниже.
            }
            System.out.printf("Введите целое число от %d до %d.%n", minimum, maximum);
        }
    }
}
