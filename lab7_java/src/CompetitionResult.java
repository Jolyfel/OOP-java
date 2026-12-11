/*26. Создать собственный класс CompetitionResult. 
Результаты соревнований по прыжкам в длину представлены в виде матрицы 5х3 
(5 спортсменов по 3 попытки у каждого). 
Найти, какой спортсмен и в какой попытке показал наилучший результат. 
Исходные и полученные результаты вывести на экран и в файл.*/

import java.util.Scanner;

public class CompetitionResult {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Matrix resultMatrix = new Matrix();
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Ошибка: введите число от 1 до 4.");
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> resultMatrix.outputMatrix();
                case 2 -> {
                    System.out.printf("%n---Введите результаты прыжков (%d спортсменов, %d попытки каждому)---%n",
                            resultMatrix.getRows(), resultMatrix.getCols());
                    resultMatrix.inputMatrix(scanner);
                }
                case 3 -> resultMatrix.findLongestJump();
                case 4 -> {
                    resultMatrix.outputToFile();
                    running = false;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Меню ===");
        System.out.println("1 - Просмотр результатов");
        System.out.println("2 - Ввод новых результатов");
        System.out.println("3 - Поиск самого лучшего прыжка");
        System.out.println("4 - Сохранить и выйти");
        System.out.print("Выберите опцию: ");
    }
}