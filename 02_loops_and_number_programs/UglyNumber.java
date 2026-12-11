// Original class name in notebook: ugly
// WAP to input a number and check whether it is an ugly number or not.
// (a number whose only prime factors are 2, 3 and 5) Eg: 30, 12, 8, 9
import java.util.*;
class UglyNumber
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = x.nextInt();
        for(int i = 2; i <= 5; i++)
        {
            while(n > 0 && n % i == 0)
            {
                n /= i;
            }
        }
        if(n == 1)
        {
            System.out.println("It is ugly");
        }
        else
        {
            System.out.println("It is not ugly");
        }
    }
}
