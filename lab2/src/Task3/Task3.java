package Task3;

import utils.IoUtils;
import utils.MatrixUtils;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        // region Создание матрицы
        System.out.print("Введите размерность n: ");
        var sc = new Scanner(System.in);
        IoUtils.checkNextInt(sc);
        var n = sc.nextInt();
        int[][] matrix = new int[n][n];
        var rnd = new Random();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = rnd.nextInt(n * 2 - 1) - n + 1;
            }
        }
        // endregion

        // region Вывод матрицы
        System.out.println("Сгенерирована матрица:");
        MatrixUtils.printMatrix(matrix);
        // endregion

        // region Сортировка
        System.out.print("Введите k - по какой строке сортировать: ");
        IoUtils.checkNextInt(sc);
        var k = sc.nextInt();

        matrix = MatrixUtils.transposeMatrix(matrix, n);
//        var myComparator = new MyComparator(k);
        Arrays.sort(matrix, (o1, o2) -> Integer.compare(o2[k], o1[k]));
        matrix = MatrixUtils.transposeMatrix(matrix, n);

        System.out.println("Отсортированная матрица:");
        MatrixUtils.printMatrix(matrix);
        IoUtils.printGreeting();
        //endregion
    }
}

/**
 * Сравнивает k-е элементы массива int
 */
/*class MyComparator implements Comparator<int[]> {
    private final int k;

    MyComparator(int k) {
        this.k = k;
    }

    @Override
    public int compare(int[] o1, int[] o2) {
        return Integer.compare(o1[k], o2[k]);
    }
}*/
