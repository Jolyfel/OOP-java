/*26. Создать собственный класс CompetitionResult. 
Результаты соревнований по прыжкам в длину представлены в виде матрицы 5х3 
(5 спортсменов по 3 попытки у каждого). 
Найти, какой спортсмен и в какой попытке показал наилучший результат. 
Исходные и полученные результаты вывести на экран и в файл.*/

import java.util.Scanner;

public class CompetitionResult {
    
    private static double[][] inputMatrix(int r, int c){
        Scanner scanner = new Scanner(System.in);
        double[][] arr = new double[r][c];
        for(int i = 0; i < r; i++){
            System.out.printf("Введите длину прыжка спортсмена No.%d: ", i + 1);
            for (int j = 0; j < c; j++){
                double len = scanner.nextDouble();
                arr[i][j] = len;
            }
        }
        scanner.close();
        return arr;
    }

    private static void outputMatrix(double[][] matrix, int r, int c){
        System.out.println("----------------------------------");
        System.out.println("| Спортсмен |      Прыжки, м     |");
        System.out.println("----------------------------------");

        for(int i = 0; i < r; i++){
            System.out.printf("| No.%d      |", i + 1);
            for(int j = 0; j < c; j++){
                System.out.printf(" %.2f |", matrix[i][j]);
            }
            System.out.println("\n----------------------------------");
        }
    }

    private static void findLongestJump(double[][] matrix, int r, int c){
        double longestJump = matrix[0][0];
        int id_jumper = 0, id_try = 0;

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if (matrix[i][j] > longestJump){
                    longestJump = matrix[i][j];
                    id_jumper = i; id_try = j;
                }
            }
        }
        System.out.printf("Самый длинный прыжок (Спортсмен No.%d, попытка No.%d): %.2fм", id_jumper + 1, id_try + 1, longestJump);
    }

    public static void main(String[] args){
        System.out.println("Программа запущена");
        Scanner scanner = new Scanner(System.in);

        int rows = 5, cols = 3;
        double[][] resultMatrix = inputMatrix(rows, cols);

        System.out.println("---Результаты прыжков---");
        outputMatrix(resultMatrix, rows, cols);
        findLongestJump(resultMatrix, rows, cols);
        
        scanner.close();
    }
}