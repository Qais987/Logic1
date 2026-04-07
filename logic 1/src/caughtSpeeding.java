public class caughtSpeeding {
    public static int caughtSpeeding(int speed, boolean isBirthday) {
        int limit1 = 60, limit2 = 80;
        if (isBirthday) { limit1 += 5; limit2 += 5; }
        if (speed <= limit1) return 0;
        else if (speed <= limit2) return 1;
        else return 2;
    }

    public static void main(String[] args) {
        System.out.println(caughtSpeeding(60, false));
        System.out.println(caughtSpeeding(65, false));
        System.out.println(caughtSpeeding(65, true));
    }
}