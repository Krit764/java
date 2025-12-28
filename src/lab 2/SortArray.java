import java.util.Arrays;

public class SortArray {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 7};

        // Ascending
        Arrays.sort(arr);
        System.out.print("Ascending: ");
        for (int i : arr) System.out.print(i + " ");
        System.out.println();

        // Descending
        System.out.print("Descending: ");
        for (int i = arr.length-1; i >= 0; i--) System.out.print(arr[i] + " ");
    }
}
