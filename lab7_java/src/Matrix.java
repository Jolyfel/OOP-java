import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Matrix {
    private static final int ROWS = 5;
    private static final int COLS = 3;

    private final double[][] matrix = new double[ROWS][COLS];
    private boolean filled = false;

    public int getRows() {
        return ROWS;
    }

    public int getCols() {
        return COLS;
    }

    public void inputMatrix(Scanner scanner) {
        for (int i = 0; i < ROWS; i++) {
            System.out.printf("Введите длины прыжков спортсмена No.%d: ", i + 1);
            for (int j = 0; j < COLS; j++) {
                matrix[i][j] = scanner.nextDouble();
            }
        }
        filled = true;
        System.out.println("Данные успешно введены.");
    }

    public void outputMatrix() {
        if (!filled) {
            System.out.println("Сначала введите результаты (пункт 2).");
            return;
        }
        System.out.println("----------------------------------");
        System.out.println("| Спортсмен |      Прыжки, м     |");
        System.out.println("----------------------------------");
        for (int i = 0; i < ROWS; i++) {
            System.out.printf("| No.%d      |", i + 1);
            for (int j = 0; j < COLS; j++) {
                System.out.printf(" %.2f |", matrix[i][j]);
            }
            System.out.println("\n----------------------------------");
        }
    }

    public void findLongestJump() {
        if (!filled) {
            System.out.println("Сначала введите результаты (пункт 2).");
            return;
        }
        System.out.print(buildLongestJumpString());
    }

    public void outputToFile() {
        if (!filled) {
            System.out.println("Сначала введите результаты (пункт 2).");
            return;
        }
        try (FileWriter matrixWriter = new FileWriter("results.txt")) {
            matrixWriter.write("---Результаты прыжков---\n");
            matrixWriter.write("----------------------------------\n");
            matrixWriter.write("| Спортсмен |      Прыжки, м     |\n");
            matrixWriter.write("----------------------------------\n");

            for (int i = 0; i < ROWS; i++) {
                matrixWriter.write("| No." + (i + 1) + "      |");
                for (int j = 0; j < COLS; j++) {
                    matrixWriter.write(String.format(" %.2f |", matrix[i][j]));
                }
                matrixWriter.write("\n----------------------------------\n");
            }
            matrixWriter.write("\n" + buildLongestJumpString());
            System.out.println("Результаты сохранены в файл results.txt");
        } catch (IOException e) {
            System.out.println("Произошла ошибка при записи в файл: " + e.getMessage());
        }
    }

    private String buildLongestJumpString() {
        double longestJump = matrix[0][0];
        int idJumper = 0, idTry = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (matrix[i][j] > longestJump) {
                    longestJump = matrix[i][j];
                    idJumper = i;
                    idTry = j;
                }
            }
        }
        return String.format(
                "Самый длинный прыжок (Спортсмен No.%d, попытка No.%d): %.2fм%n",
                idJumper + 1, idTry + 1, longestJump);
    }
}