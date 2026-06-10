public class Majority {
    public static int findMajority(int[] arr) {
        int candidate = 0;
        int count = 0;
        
        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        
        return candidate;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 3};
        
        int result = findMajority(arr);
        System.out.println("Majority Element: " + result); // Output: 3
    }
}