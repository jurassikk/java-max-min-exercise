import java.util.List;

public class MaxFinder {

    /**
     * Находит максимальное значение в списке целых чисел.
     * Если список пуст или null — возвращает Integer.MIN_VALUE.
     */
    public static int findMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return Integer.MIN_VALUE;
        }

        int max = numbers.get(0);
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}
