// Original class name in notebook: menu
// Menu-driven program:
//   1) Input two numbers and print the smaller one
//   2) Input a number and check whether it is a buzz number or not
// (buzz number: divisible by 7 or ends with 7)
import java.util.*;
class MenuDriven
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter your choice");
        char ch = x.next().charAt(0);
        switch(ch)
        {
            case '1':
                System.out.println("Enter two numbers");
                int a = x.nextInt();
                int b = x.nextInt();
                if(a > b)
                {
                    System.out.println(b + " is smaller");
                }
                else
                {
                    System.out.println(a + " is smaller");
                }
                break;
            case '2':
                System.out.println("Enter a number");
                int c = x.nextInt();
                if(c % 7 == 0)
                {
                    System.out.println("It is a buzz no.");
                }
                else if(c % 10 == 7)
                {
                    System.out.println("It is a buzz no.");
                }
                else
                {
                    System.out.println("Not a buzz no.");
                }
                break;
            default:
                System.out.println("Wrong choice");
        }
    }
}
// Variable Description Table (VDT): ch (char), a, b, c (int) - each stores a value
