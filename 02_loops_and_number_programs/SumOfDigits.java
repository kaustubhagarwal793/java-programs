// Original class name in notebook: number   (notebook date: 16.10.24, while loop)
// WAP to input a number. Print the sum of its digits.
import java.util.*;
class SumOfDigits
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = x.nextInt();
        int r = 0, k = 0;
        while(n != 0)
        {
            k = n % 10;
            r = r + k;
            n = n / 10;
        }
        System.out.println("Sum of digits = " + r);
    }
}
