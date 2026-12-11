import java.util.Arrays;

public class problem2 {

    public static void merge(int[] A, int m, int[] B, int n) {

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (i >= 0 && j >= 0) {

            if (A[i] > B[j]) {
                A[k] = A[i];
                i--;
            } else {
                A[k] = B[j];
                j--;
            }

            k--;
        }

        while (j >= 0) {
            A[k] = B[j];
            j--;
            k--;
        }
    }

    public static void main(String[] args) {

        int[] A = {1, 5, 6, 7, 9, 0, 0, 0, 0};
        int[] B = {2, 6, 7, 8};

        merge(A, 5, B, 4);

        System.out.println(Arrays.toString(A));
    }
}
