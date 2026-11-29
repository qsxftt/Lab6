package Lab6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Task1 {
    public static void menu() {
        System.out.println("\nМЕНЮ");
        System.out.println("1. Выполнить расчет");
        System.out.println("2. История расчетов (сортировка)");
        System.out.println("3. Демонстрация ООП, enum и record");
        System.out.println("4. О программе");
        System.out.println("5. Об авторе");
        System.out.println("6. Выход");
        System.out.print("Выберите действие 1-6: ");
    }

    public static void author() {
        System.out.println("\nОб авторе");
        System.out.println("Автор: Анисимов Данил РИ-250911");
    }

    public static void info() {
        System.out.println("\nИнформация о программе");
        System.out.println("Развитие программы расчёта гипотенузы (ЛР 2-5) с enum и record.");
        System.out.println("Перечисление FigureType хранит допустимые виды фигур, их названия и вычисляемую линию.");
        System.out.println("Запись CalculationResult хранит неизменяемый результат расчёта и реализует Comparable<CalculationResult>.");
        System.out.println("История расчётов сортируется по возрастанию площади через Collections.sort().");
    }

    public static int readInt(Scanner scanner) {
        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        } else {
            scanner.next();
            return -1;
        }
    }

    public static double dataVerification(Scanner scanner, String text) {
        while (true) {
            System.out.print(text);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                if (value > 0) {
                    return value;
                } else {
                    System.out.println("Значение должно быть положительным");
                }
            } else {
                scanner.next();
                System.out.println("Это не число. Повторите попытку");
            }
        }
    }

    public static void calculate(Scanner scanner, List<CalculationResult> history) {
        FigureType selectedType;
        while (true) {
            System.out.println("\nВыберите фигуру:");
            System.out.println("1. " + FigureType.TRIANGLE.getTitle());
            System.out.println("2. " + FigureType.RECTANGLE.getTitle());
            System.out.print("Ваш выбор: ");
            int typeChoice = readInt(scanner);
            if (typeChoice == 1) {
                selectedType = FigureType.TRIANGLE;
                break;
            } else if (typeChoice == 2) {
                selectedType = FigureType.RECTANGLE;
                break;
            }
            System.out.println("Нет такого пункта. Введите 1 или 2");
        }

        System.out.print("Введите цвет фигуры: ");
        String color = scanner.next();

        Figure figure;
        double mainLine;

        switch (selectedType) {
            case TRIANGLE:
                double a = dataVerification(scanner, "Введите первый катет: ");
                double b = dataVerification(scanner, "Введите второй катет: ");
                RightTriangle triangle = new RightTriangle(color, a, b);
                mainLine = triangle.calculateHypotenuse();
                figure = triangle;
                break;
            case RECTANGLE:
                double width = dataVerification(scanner, "Введите ширину: ");
                double height = dataVerification(scanner, "Введите высоту: ");
                Rectangle rectangle = new Rectangle(color, width, height);
                mainLine = rectangle.calculateDiagonal();
                figure = rectangle;
                break;
            default:
                return;
        }

        CalculationResult result = new CalculationResult(
                figure.getType(),
                figure.getColor(),
                mainLine,
                figure.calculateArea()
        );
        history.add(result);

        System.out.println("Результат: " + figure.getInfo());
        System.out.println("Сохранено в историю: " + result.formatResult());
    }

    public static void showHistory(List<CalculationResult> history) {
        if (history.isEmpty()) {
            System.out.println("\nИстория расчетов пока пуста.");
            return;
        }

        List<CalculationResult> sorted = new ArrayList<>(history);
        Collections.sort(sorted);

        System.out.println("\nИстория расчетов (отсортирована по площади):");
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ") " + sorted.get(i).formatResult());
        }
    }

    public static void demo() {
        System.out.println("\nДоступные типы фигур (enum FigureType):");
        FigureType[] types = FigureType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println("- " + types[i] + ": " + types[i].getTitle() + " (" + types[i].getLineName() + ")");
        }

        Figure[] figures = new Figure[4];
        figures[0] = new RightTriangle("Зеленый", 6, 8);
        figures[1] = new Rectangle("Желтый", 3, 4);
        figures[2] = new RightTriangle("Синий", 3, 4);
        figures[3] = new Rectangle("Черный", 4, 4);

        Arrays.sort(figures);
        System.out.println("\nФигуры после сортировки (Comparable в Figure):");
        for (int i = 0; i < figures.length; i++) {
            System.out.println(figures[i].getInfo());
        }

        List<CalculationResult> demoResults = new ArrayList<>();
        demoResults.add(new CalculationResult(FigureType.TRIANGLE, "Зеленый", 10.0, 24.0));
        demoResults.add(new CalculationResult(FigureType.RECTANGLE, "Желтый", 5.0, 12.0));
        demoResults.add(new CalculationResult(FigureType.TRIANGLE, "Синий", 5.0, 6.0));

        System.out.println("\nЗаписи (record CalculationResult) до сортировки:");
        for (int i = 0; i < demoResults.size(); i++) {
            System.out.println(demoResults.get(i));
        }

        Collections.sort(demoResults);
        System.out.println("\nЗаписи после Collections.sort (Comparable в record):");
        for (int i = 0; i < demoResults.size(); i++) {
            System.out.println(demoResults.get(i).formatResult());
        }

        CalculationResult r1 = new CalculationResult(FigureType.TRIANGLE, "Синий", 5.0, 6.0);
        CalculationResult r2 = new CalculationResult(FigureType.TRIANGLE, "Синий", 5.0, 6.0);
        System.out.println("\nequals и hashCode в record (сгенерированы автоматически):");
        System.out.println("r1.equals(r2): " + r1.equals(r2));
        System.out.println("r1.hashCode() = " + r1.hashCode() + ", r2.hashCode() = " + r2.hashCode());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<CalculationResult> history = new ArrayList<>();
        boolean isRunning = true;

        while (isRunning) {
            menu();
            int choice = readInt(scanner);

            switch (choice) {
                case 1:
                    calculate(scanner, history);
                    break;
                case 2:
                    showHistory(history);
                    break;
                case 3:
                    demo();
                    break;
                case 4:
                    info();
                    break;
                case 5:
                    author();
                    break;
                case 6:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Нет такого пункта. Введите число от 1 до 6");
                    break;
            }
        }
    }
}
