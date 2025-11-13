package PEMDAS.Studkas4;
import java.util.ArrayList;
import java.util.Arrays;

public class ReverseEvenNumbers {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 8, 7};

        ArrayList<Integer> evenIndexes = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenIndexes.add(i);
            }
        }

        int left_index = 0;
        int right_index = evenIndexes.size() - 1;
        while (left_index < right_index) {
            int i = evenIndexes.get(left_index);
            int j = evenIndexes.get(right_index);

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            left_index++;
            right_index--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
