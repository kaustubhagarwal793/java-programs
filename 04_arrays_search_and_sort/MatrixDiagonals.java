// Original class name in notebook: array
// WAP in Java to input numbers and then print the left and right diagonals in matrix form.
import java.util.*;
class MatrixDiagonals
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter size");
        int n = x.nextInt();
        int a[][] = new int[n][n];
        System.out.println("Enter elements");
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                a[i][j] = x.nextInt();
            }
        }
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(i == j || (i + j) == n - 1)
                    System.out.print(a[i][j]);
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
