import java.util.HashSet;

public class Pair {
    public static void findPairs(int[] arr, int target) {
        HashSet<Integer> seen = new HashSet<>();
        
        System.out.print("Output: [");
        boolean first = true;
        
        for (int num : arr) {
            int complement = target - num;
            
            if (seen.contains(complement)) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print("(" + complement + "," + num + ")");
                first = false;
            }
            
            seen.add(num);
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 3, 2, 4};
        int target = 6;
        
        findPairs(arr, target); // Output: [(1,5), (2,4)]
    }
}