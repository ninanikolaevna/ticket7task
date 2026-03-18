import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class MultiCatchExample {

    public static void main(String[] args) {
        MultiCatchExample demo = new MultiCatchExample();

        System.out.println("1сц Файл не найден");
        demo.processUserData("nonexistent.txt", "42");

        System.out.println("\n2сц Некорректное число");
        demo.processUserData("data.txt", "not_a_number");

        System.out.println("\n3сц Все хорошо");
        demo.processUserData("data.txt", "42");
    }

    public void processUserData(String filename, String ageInput) {
        BufferedReader reader = null;

        try {
            // Попытка открыть файл и прочитать первую строку
            reader = new BufferedReader(new FileReader(filename));
            String firstLine = reader.readLine();
            System.out.println("Первая строка файла: " + firstLine);

            // Попытка преобразовать строку в число
            int age = Integer.parseInt(ageInput);
            System.out.println("Возраст пользователя: " + age);

            // Проверка корректности возраста
            if (age < 0 || age > 150) {
                throw new IllegalArgumentException("Некорректный возраст: " + age);
            }

        } catch (FileNotFoundException | NumberFormatException e) {
            // MULTI-CATCH: обрабатываем два разных типа исключений одинаково
            // FileNotFoundException - когда файл не найден
            // NumberFormatException - когда не удается преобразовать строку в число
            System.out.println("Ошибка ввода: " + e.getMessage());
            System.out.println("Тип исключения: " + e.getClass().getSimpleName());

        } catch (IllegalArgumentException e) {
            // Обрабатываем логические ошибки (некорректный возраст)
            System.out.println("Логическая ошибка: " + e.getMessage());

        } catch (IOException e) {
            // Обрабатываем другие ошибки ввода-вывода
            System.out.println("Системная ошибка ввода-вывода: " + e.getMessage());

        } finally {
            // В блоке finally всегда закрываем ресурсы
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("Ресурс закрыт");
                }
            } catch (IOException e) {
                System.out.println("Ошибка при закрытии: " + e.getMessage());
            }
        }

        System.out.println("Метод завершил выполнение");
    }
}