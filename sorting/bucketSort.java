
import java.util.*;

public class bucketSort {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter size of array:");
        int n = in.nextInt();

        float[] arr = new float[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = in.nextFloat();
        }

        System.out.println("Before sorting:");
        for(float num : arr) {
            System.out.print(num + " ");
        }

        BucketSort(arr, n);

        System.out.println("\nAfter sorting:");
        for(float num : arr) {
            System.out.print(num + " ");
        }
    }

    static void BucketSort(float[] arr, int n) {
        float[][] bucket = new float[10][10];
        int[] count = new int[10];

        for(int i = 0; i < n; i++) {
            int ind = (int)(arr[i] * 10);

            bucket[ind][count[ind]] = arr[i];
            count[ind]++;
        }

        for(int i = 0; i < 10; i++) {
            for(int j = 1; j < count[i]; j++) {
                float key = bucket[i][j];
                int k = j - 1;
                while(k >= 0 && bucket[i][k] > key) {
                bucket[i][k + 1] = bucket[i][k];
                k--;
                }
                bucket[i][k + 1] = key;
            }
        }

        int index = 0;

        for(int i = 0; i < 10; i++) {
            for(int j = 0; j < count[i]; j++) {
                arr[index++] = bucket[i][j];
            }
        }
    }
}
