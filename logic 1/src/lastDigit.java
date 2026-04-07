public class lastDigit {
    public static boolean lastDigit(int a, int b, int c) {
        int la = a % 10, lb = b % 10, lc = c % 10;
        return la == lb || la == lc || lb == lc;
    }

    public static void main(String[] args) {
        System.out.println(lastDigit(23, 19, 13));
        System.out.println(lastDigit(23, 19, 12));
        System.out.println(lastDigit(23, 19, 3));
    }
}