// Original class name in notebook: prime
// WAP to input a number and check whether it is prime or not.
// (a prime number has only 2 factors: 1 and itself)
import java.util.*;
class PrimeCheck
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = x.nextInt();
        int c = 0;
        for(int i = 1; i <= n; i++)
        {
            if(n % i == 0)
            {
                c++;
            }
        }
        if(c == 2)
        {
            System.out.println("It is a prime no.");
        }
        else
        {
            System.out.println("It is not a prime no.");
        }
    }
}
