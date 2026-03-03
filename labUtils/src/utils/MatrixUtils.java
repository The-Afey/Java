package utils;

public class MatrixUtils {
    /**
     * @param matrix Матрица, которая будет выведена
     */
    public static void printMatrix(int[][] matrix) {
        for (int[] ints : matrix) {
            for (int anInt : ints) {
                System.out.print(anInt + "\t");
            }
            System.out.println();
        }
    }

    /**
     * Транспонирует переданную матрицу
     * @param matrix Исходная матрица
     * @param matrixSize Размер матрицы
     * @return Транспонированную матрицу
     */
    public static int[][] transposeMatrix(int[][] matrix, int matrixSize){
        var transponsedMatrix = new int[matrixSize][matrixSize];
        for (int i = 0; i < matrixSize; i++) {
            for (int j = 0; j < matrixSize; j++) {
                transponsedMatrix[i][j] = matrix[j][i];
            }
        }
        return transponsedMatrix;
    }
}
