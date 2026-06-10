import java.util.Arrays;

public class product {
    public static int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        
        int leftProduct = 1;
        for (int i = 0; i < n; i++) {
            result[i] = leftProduct;
            leftProduct *= arr[i];
        }
        
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= rightProduct;
            rightProduct *= arr[i];
        }
        
        return result;
    }

    public static void main(String[] args) {
        int[] testInput = {1, 2, 3, 4};
        
        int[] output = productExceptSelf(testInput);
        
        System.out.println(Arrays.toString(output));
    }
}