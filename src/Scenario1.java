public class Scenario1 {

    public static int[] resizeRoster(int[] oldRoster, int newSize) {
        int[] newRoster = new int[newSize];
        for (int i = 0; i < oldRoster.length; i++) {
            newRoster[i] = oldRoster[i];
        }
        return newRoster;
    }

    public static void main(String[] args) {

        int[] oldRoster = new int[20];
        int currentID = 1000;
        for (int i = 0; i < oldRoster.length; i++) {
            oldRoster[i] = currentID;
            currentID++;
        }

        int newSize = 42;
        int[] newRoster = resizeRoster(oldRoster, newSize);

        System.out.println("Old Roster:");
        for (int i = 0; i < oldRoster.length; i++) {
            System.out.print(oldRoster[i] + " ");
        }

        System.out.println("\n\nNew Roster:");
        for (int i = 0; i < newRoster.length; i++) {
            System.out.print(newRoster[i] + " ");
        }
    }
}
