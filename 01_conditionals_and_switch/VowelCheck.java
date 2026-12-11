// Original class name in notebook: vowel
// WAP to input a letter and check whether it is a vowel or not.
import java.util.*;
class VowelCheck
{
    public static void main()
    {
        Scanner x = new Scanner(System.in);
        System.out.println("Enter the letter");
        char ch = x.next().charAt(0);
        switch(ch)
        {
            case 'a':
            case 'A':
            case 'e':
            case 'E':
            case 'i':
            case 'I':
            case 'o':
            case 'O':
            case 'u':
            case 'U':
                System.out.println("The letter is a vowel");
                break;
            default:
                System.out.println("The letter is not a vowel");
        }
    }
}
// VDT: ch (char) - to input a letter
