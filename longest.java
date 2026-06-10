import java.util.HashSet;

public class longest {
    public static int longestConsecutive(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) set.add(num);
        
        int longest = 0;
        
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;
                
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    currentStreak++;
                }
                
                longest = Math.max(longest, currentStreak);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] testInput = {100, 4, 200, 1, 3, 2};
        
        int result = longestConsecutive(testInput);
        
        System.out.println("Length of longest consecutive sequence: " + result);
    }
}