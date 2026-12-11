// Original class name in notebook: array
// WAP to input 10 names and their respective phone numbers. Search for a particular
// number and, if found, print the name; else print an appropriate message. (linear search)
import java.util.*;
class LinearSearchPhone
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        String a[] = new String[10];
        long b[] = new long[10];
        for(int i = 0; i < 10; i++)
        {
            System.out.println("Enter name and contact number");
            a[i] = x.next();
            b[i] = x.nextLong();
        }
        System.out.println("Enter particular number");
        long s = x.nextLong();
        for(int i = 0; i < 10; i++)
        {
            if(b[i] == s)
            {
                System.out.println("The name is " + a[i]);
                System.exit(0);
            }
        }
        System.out.println("Search unsuccessful");
    }
}
