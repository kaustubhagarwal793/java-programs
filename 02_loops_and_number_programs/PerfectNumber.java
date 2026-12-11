// Original class name in notebook: perfect
// WAP to input a number and check whether it is a perfect number or not.
// (a number equal to the sum of its factors, excluding itself) Eg: 6, 28, 496, 8128
import java.util.*;
class PerfectNumber
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = x.nextInt();
        int s = 0;
        for(int i = 1; i < n; i++)
        {
            if(n % i == 0)
            {
                s = s + i;
            }
        }
        if(n > 0 && s == n)
        {
            System.out.println("Perfect no.");
        }
        else
        {
            System.out.println("Not a perfect no.");
        }
    }
}
