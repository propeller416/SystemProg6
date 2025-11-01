import java.util.Scanner;

public class Main {

    //ИСКЛЮЧЕНИЕ №1
    //обработка отрицательных чисел
    static class NegativeNumberException extends Exception {
        // Конструктор принимает сообщение об ошибке
        public NegativeNumberException(String message) {
            super(message); // Передаем сообщение родительскому классу Exception
        }
    }

    //ИСКЛЮЧЕНИЕ №2
    //обработка выхода за диапазон
    static class InvalidRangeException extends Exception {
        public InvalidRangeException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введите число: ");
            int number = scanner.nextInt();
            validateNumber(number);
            System.out.println("Число корректно: " + number);

        } catch (NegativeNumberException e) {
            //первое пользовательское исключение
            System.err.println("Поймано NegativeNumberException: " + e.getMessage());
        } catch (InvalidRangeException e) {
            //второе пользовательское исключение
            System.err.println("Поймано InvalidRangeException: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    //метод, который использует исключения
    public static void validateNumber(int number)
            throws NegativeNumberException, InvalidRangeException {

        //проверка на первое пользовательское исключение
        if (number < 0) {
            throw new NegativeNumberException("Число " + number + " отрицательное!");
        }

        //проверка на второе пользовательское исключение
        if (number > 1000) {
            throw new InvalidRangeException("Число " + number + " превышает 1000!");
        }

        //дополнительная проверка
        if (number == 0) {
            throw new InvalidRangeException("Число не может быть нулем!");
        }
    }
}