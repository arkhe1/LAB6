import java.util.Random;

public class Scenario2 {

    public static int[] rotateRight(int[] arr) {
        int[] rotated = new int[arr.length];
        rotated[0] = arr[arr.length - 1];
        for (int i = 0; i < arr.length - 1; i++) {
            rotated[i + 1] = arr[i];
        }
        return rotated;
    }

    public static void main(String[] args) {

        Random r = new Random();
        int size = r.nextInt(11) + 10;
        int[] original = new int[size];

        for (int i = 0; i < size; i++) {
            original[i] = r.nextInt(100);
        }

        System.out.println("Original Array:");
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }

        int[] rotated = rotateRight(original);

        System.out.println("\n\nRotated Array:");
        for (int i = 0; i < rotated.length; i++) {
            System.out.print(rotated[i] + " ");
        }
    }
}
