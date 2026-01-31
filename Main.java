import db.DBManager;

public class Main {
    public static void main(String[] args) {
        System.out.println("Тест подключения:");
        System.out.println(DBManager.testConnection());

        System.out.println("\nВсе кандидаты из базы:");
        for (String candidate : DBManager.getAllCandidates()) {
            System.out.println(candidate);
        }

        System.out.println("\nВсе вопросы из базы:");
        for (String question : DBManager.getAllQuestions()) {
            System.out.println(question);
        }

        System.out.println("\nДобавляем новый вопрос:");
        System.out.println(DBManager.addQuestion("Что такое полиморфизм?", 12));

        System.out.println("\nВопросы после добавления:");
        for (String question : DBManager.getAllQuestions()) {
            System.out.println(question);
        }

        System.out.println("\nОбновляем баллы вопроса ID=1:");
        System.out.println(DBManager.updateQuestionPoints(1, 20));

        System.out.println("\nВопросы после обновления:");
        for (String question : DBManager.getAllQuestions()) {
            System.out.println(question);
        }

        System.out.println("\nУдаляем вопрос ID=3:");
        System.out.println(DBManager.deleteQuestion(3));

        System.out.println("\nВопросы после удаления:");
        for (String question : DBManager.getAllQuestions()) {
            System.out.println(question);
        }

        System.out.println("\nГотово.");
    }
}