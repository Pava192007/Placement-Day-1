public class HarshadNumber {
    public static void main(String[] args) {
        int n = 18, temp = n, sum = 0;

        while (temp > 0) {
            int d = temp % 10;
            sum += d;
            temp /= 10;
        }

        if (n % sum == 0)
            System.out.println(n + " is a Harshad Number");
        else
            System.out.println(n + " is not a Harshad Number");
    }
}

