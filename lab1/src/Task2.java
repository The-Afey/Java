import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) { // Задание 2
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите кол-во чисел: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.print("Введите числа через пробел: ");
        for (int i = 0; i < n; i++)
            nums[i] = sc.nextInt();

        System.out.print("Чётные: ");
        for (int i = 0; i < n; i++)
            if (nums[i] % 2 == 0)
                System.out.print(nums[i] + " ");

        System.out.print("\nНечётные: ");
        for (int i = 0; i < n; i++)
            if (nums[i] % 2 == 1)
                System.out.print(nums[i] + " ");
    }
}
