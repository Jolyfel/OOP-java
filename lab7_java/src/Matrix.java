import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Matrix {
    private static final int ROWS = 5;
    private static final int COLS = 3;
    private static double[][] matrix = new double[ROWS][COLS];

    public static int getRows(){
        return ROWS;
    }
    public static int getCols(){
        return COLS;
    }

    public static void inputMatrix(){
        Scanner scanner = new Scanner(System.in);
        for(int i = 0; i < ROWS; i++){
            System.out.printf("Введите длины прыжков спортсмена No.%d: ", i + 1);
            for (int j = 0; j < COLS; j++){
                double len = scanner.nextDouble();
                matrix[i][j] = len;
            }
        }
        scanner.close();
    }

    public static void outputMatrix(){
        System.out.println("----------------------------------");
        System.out.println("| Спортсмен |      Прыжки, м     |");
        System.out.println("----------------------------------");

        for(int i = 0; i < ROWS; i++){
            System.out.printf("| No.%d      |", i + 1);
            for(int j = 0; j < COLS; j++){
                System.out.printf(" %.2f |", matrix[i][j]);
            }
            System.out.println("\n----------------------------------");
        }
    }

    public static void findLongestJump(){
        double longestJump = matrix[0][0];
        int id_jumper = 0, id_try = 0;

        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if (matrix[i][j] > longestJump){
                    longestJump = matrix[i][j];
                    id_jumper = i; id_try = j;
                }
            }
        }
        System.out.printf("Самый длинный прыжок (Спортсмен No.%d, попытка No.%d): %.2fм", id_jumper + 1, id_try + 1, longestJump);
    }

    public static void outputToFile(){
        try {
            FileWriter matrixWriter = new FileWriter("results.txt");
            matrixWriter.write("----------------------------------\n");
            matrixWriter.write("| Спортсмен |      Прыжки, м     |\n");
            matrixWriter.write("----------------------------------\n");

            for(int i = 0; i < ROWS; i++){
                matrixWriter.write("| No." + i+1 + "      |");
                for(int j = 0; j < COLS; j++){
                    matrixWriter.write(" " + matrix[i][j] + " |");
                }
                matrixWriter.write("\n----------------------------------");
            }
        } catch (IOException e) {
            System.out.println("Произошла ошибка при записи в файл");
        }
  
    }
}

