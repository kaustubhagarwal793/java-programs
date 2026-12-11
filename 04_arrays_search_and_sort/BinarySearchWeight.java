// Original class name in notebook: weight
// WAP to input names and weights and search for a particular weight.
// If found, print the corresponding name. (binary search)
// Binary search needs sorted data, so the weights must be entered in ascending order.
import java.util.*;
class BinarySearchWeight
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter size for array");
        int n = x.nextInt();
        String b[] = new String[n];
        int a[] = new int[n];
        for(int i = 0; i < n; i++)
        {
            System.out.println("Enter name and weight (weights in ascending order)");
            b[i] = x.next();
            a[i] = x.nextInt();
        }
        System.out.println("Enter particular weight");
        int key = x.nextInt();
        int l = 0, u = n - 1, m;
        while(l <= u)
        {
            m = (l + u) / 2;
            if(a[m] == key)
            {
                System.out.println("Found at " + m + ", Name is " + b[m]);
                System.exit(0);
            }
            else if(a[m] < key)
            {
                l = m + 1;
            }
            else
            {
                u = m - 1;
            }
        }
        System.out.println("Search unsuccessful");
    }
}
