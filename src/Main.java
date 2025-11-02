import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите уравнение (5 символов): ");
        String input = scanner.nextLine();

        char op = input.charAt(1); // знак '+' или '-'
        char equalSign = input.charAt(3); // знак '='

        // Проверим, что второй символ '+' или '-', а четвёртый '='
        if ((op != '+' && op != '-') || equalSign != '=') {
            System.out.println("Неверный формат уравнения");
            return;
        }

        // Извлечем символы: a, b, c
        char a = input.charAt(0);
        char b = input.charAt(2);
        char c = input.charAt(4);

        // Найдем, где буква 'x'
        int xValue = 0;
        if (a == 'x') {
            int num2 = Character.getNumericValue(b);
            int num3 = Character.getNumericValue(c);
            if (op == '+') {
                xValue = num3 - num2;
            } else { // op == '-'
                xValue = num3 + num2;
            }
        } else if (b == 'x') {
            int num1 = Character.getNumericValue(a);
            int num3 = Character.getNumericValue(c);
            if (op == '+') {
                xValue = num3 - num1;
            } else { // '-'
                xValue = num1 - num3;
            }
        } else if (c == 'x') {
            int num1 = Character.getNumericValue(a);
            int num2 = Character.getNumericValue(b);
            if (op == '+') {
                xValue = num1 + num2;
            } else { // '-'
                xValue = num1 - num2;
            }
        } else {
            System.out.println("Переменная x не найдена в уравнении");
            return;
        }

        System.out.println("x = " + xValue);
    }
}