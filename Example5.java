import java.util.OptionalInt;

public class Example5 {
    public static OptionalInt findIndex(int[] numbers, int t) {
        int len = numbers.length;
        int i = 0;
        while(i < len) {
            if(numbers[i] == t)
                return OptionalInt.of(i);
            else
                i = i + 1;
        }
        return OptionalInt.empty();
    }

    public static int elementIndex(int[] numbers, int num) {
        for(int i = 0; i < numbers.length; i++) {
            if(numbers[i] == num)
                return i;
        }
        return 0;
    }
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        findIndex(nums, 30).ifPresent(index -> System.out.println("Index position of 30 is: " + index));
        System.out.println(elementIndex(nums, 30));
    }
}