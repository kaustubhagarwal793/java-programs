// Original class name in notebook: armstrong
// WAP to input a number and check whether it is an Armstrong number or not.
// (a number equal to the sum of the cubes of its digits) Eg: 153 = 1^3 + 5^3 + 3^3
import java.util.*;
class ArmstrongNumber
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = x.nextInt();
        int r = 0, t = n, k;
        while(n != 0)
        {
            k = n % 10;
            r = r + (k * k * k);
            n = n / 10;
        }
        if(r == t)
        {
            System.out.println("Armstrong number");
        }
        else
        {
            System.out.println("Not an armstrong number");
        }
    }
}
