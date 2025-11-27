public class StrongNumber {
    public static void main(String[] args) {
        int n = 145, temp = n, sum = 0;

        while (temp > 0) {
            int d = temp % 10;
            int fact = 1;
            for (int i = 1; i <= d; i++) {
                fact *= i;
            }
            sum += fact;
            temp /= 10;
        }

        if (sum == n)
            System.out.println(n + " is Strong Number");
        else
            System.out.println(n + " is not Strong Number");
    }
}
