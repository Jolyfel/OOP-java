/*26. Создать собственный класс CompetitionResult. 
Результаты соревнований по прыжкам в длину представлены в виде матрицы 5х3 
(5 спортсменов по 3 попытки у каждого). 
Найти, какой спортсмен и в какой попытке показал наилучший результат. 
Исходные и полученные результаты вывести на экран и в файл.*/

import java.util.Scanner;

public class CompetitionResult {

    public static void main(String[] args){
        System.out.println("Программа запущена");
        Scanner scanner = new Scanner(System.in);

        Matrix resultMatrix = new Matrix();
        System.out.printf("\n---Введите результаты прыжков (%d спортсменов, %d попытки каждому)---\n", 
                        resultMatrix.getRows(), resultMatrix.getCols());
        resultMatrix.inputMatrix();

        System.out.println("\n---Результаты прыжков---");
        resultMatrix.outputMatrix();
        resultMatrix.findLongestJump();
        
        scanner.close();
        resultMatrix.outputToFile();
    }
}