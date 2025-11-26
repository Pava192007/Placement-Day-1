
import java.util.*;

class numberclass
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter a number: ");
        n = sc.nextInt();

        if (n > 0)
            System.out.println("Positive Number");
        else if (n < 0)
            System.out.println("Negative Number");
        else
            System.out.println("Zero");
    }
}
