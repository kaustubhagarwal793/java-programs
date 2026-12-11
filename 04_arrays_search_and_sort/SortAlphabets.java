// Original class name in notebook: sort
// WAP to input 10 alphabets and arrange them in alphabetical order. (selection sort)
// The %32 comparison treats upper and lower case letters alike.
import java.util.*;
class SortAlphabets
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter size");
        int n = x.nextInt();
        char a[] = new char[n];
        for(int i = 0; i < n; i++)
        {
            a[i] = x.next().charAt(0);
        }
        for(int i = 0; i < n - 1; i++)
        {
            int pos = i;
            for(int j = i + 1; j < n; j++)
            {
                if(a[pos] % 32 > a[j] % 32)
                {
                    pos = j;
                }
            }
            char k = a[i];
            a[i] = a[pos];
            a[pos] = k;
        }
        System.out.println("Sorted array");
        for(int i = 0; i < n; i++)
        {
            System.out.println(a[i] + ",");
        }
    }
}
