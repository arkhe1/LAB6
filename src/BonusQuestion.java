import java.util.Random;

public class BonusQuestion {

    public static void main(String[] args) {

        int[][] scores = new int[5][4];
        Random r = new Random();

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                scores[i][j] = r.nextInt(101);
            }
        }

        System.out.println("Scores Table:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(scores[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nRow Averages:");
        for (int i = 0; i < 5; i++) {
            int sum = 0;
            for (int j = 0; j < 4; j++) sum += scores[i][j];
            double avg = sum / 4.0;
            System.out.printf("%.2f\n", avg);
        }

        System.out.println("\nColumn Averages:");
        for (int j = 0; j < 4; j++) {
            int sum = 0;
            for (int i = 0; i < 5; i++) sum += scores[i][j];
            double avg = sum / 5.0;
            System.out.printf("%.2f ", avg);
        }

        int max = -1;
        int maxRow = 0;
        int maxCol = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                if (scores[i][j] > max) {
                    max = scores[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }

        System.out.println("\n\nHighest Score: " + max);
        System.out.println("Location: (" + maxRow + ", " + maxCol + ")");
    }
}
