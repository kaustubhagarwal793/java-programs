// Original class name in notebook: sorting
// WAP to input n names of students along with percentage and print the top three.
// (bubble sort in ascending order, then print the last three)
import java.util.*;
class TopThreeStudents
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter size of array (at least 3)");
        int n = x.nextInt();
        String name[] = new String[n];
        double per[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            name[i] = x.next();
            per[i] = x.nextDouble();
        }
        int i, j;
        for(i = 0; i < n - 1; i++)
        {
            for(j = 0; j < n - 1 - i; j++)
            {
                if(per[j] > per[j + 1])
                {
                    double c = per[j];
                    String d = name[j];
                    name[j] = name[j + 1];
                    name[j + 1] = d;
                    per[j] = per[j + 1];
                    per[j + 1] = c;
                }
            }
        }
        System.out.println("1: " + name[n - 1] + " " + per[n - 1]);
        System.out.println("2: " + name[n - 2] + " " + per[n - 2]);
        System.out.println("3: " + name[n - 3] + " " + per[n - 3]);
    }
}
