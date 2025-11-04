import java.util.Random;

public class Scenario4 {

    public static void main(String[] args) {

        Random r = new Random();
        int[] arr = new int[30];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = r.nextInt(100) + 1;
        }

        System.out.println("Array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n\nPeaks:");
        int count = 0;
        int maxPeak = 0;

        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] > arr[i + 1]) {
                System.out.print(arr[i] + " ");
                count++;
                if (arr[i] > maxPeak) maxPeak = arr[i];
            }
        }

        System.out.println("\n\nTotal Peaks: " + count);
        System.out.println("Tallest Peak: " + maxPeak);
    }
}
