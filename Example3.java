// Average of array elements

public class Example3 {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int sum = 0;
        double avg = 0.0;
        
        for(int number : nums) {
            sum += number;
        }
        avg = sum / nums.length;
        System.out.println(avg);
    }
}