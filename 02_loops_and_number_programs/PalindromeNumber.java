// Original class name in notebook: calculate
// WAP to input a number and check whether it is a palindrome or not.
// (a number equal to its reverse) Eg: 22 = 22
import java.util.*;
class PalindromeNumber
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter any number");
        int n = x.nextInt();
        int rev = 0, d, t = n;
        while(t != 0)
        {
            d = t % 10;
            rev = rev * 10 + d;
            t = t / 10;
        }
        if(rev == n)
        {
            System.out.println("Palindrome no.");
        }
        else
        {
            System.out.println("Not a palindrome no.");
        }
    }
}
