import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaxFinder {

    public static int findMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return Integer.MIN_VALUE;
        }
        int max = numbers.get(0);
        for (int num : numbers) {
            if (num > max) max = num;
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество элементов: ");
        int n = sc.nextInt();

        List<Integer> list = new ArrayList<>();
        System.out.println("Введите " + n + " целых чисел:");

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int max = findMax(list);
        System.out.println("Максимальное значение: " + max);

        sc.close();
    }
}
