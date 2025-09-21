import java.util.HashSet;
import java.util.Set;

public class Example4 {
    public static boolean contains(int[] nums, int key) {
        for(int number : nums) {
            if(number == key)
                return true;
        }
        return false;
    }

    public static boolean hasUniqueValues(int[] numbers) {
        Set<Integer> uniqueElements = new HashSet<>();
        for(int number : numbers) {
            if(!uniqueElements.add(number)) {
                return false;
            }
        }
        return true;
    }

    public static boolean containsCons(int[] numbers) {
        HashSet<Integer> set = new HashSet<>();
        int min = Integer.MAX_VALUE;
        // aading all elements and finding min value
        for(int num : numbers) {
            set.add(num);
            if(num < min)
                min = num;
        }

        // check for n consecutive numbers starting from minimum
        for(int i = 0; i < numbers.length; i++) {
            if(!set.contains(min + i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int[] cons = {11, 12, 13, 14, 15};

        System.out.println(contains(nums, 30));
        System.out.println(contains(nums, 80));

        // check array having unique values or not
        if(hasUniqueValues(nums)) {
            System.out.println("Unique array");
        }
        else {
            System.out.println("Not an unique array");
        }

        // check array having consecutive numbers
        if(containsCons(cons)) {
            System.out.println("All consecutive numbers are found");
        } 
        else {
            System.out.println("A number is missing in the sequence.");
        }
    }
}