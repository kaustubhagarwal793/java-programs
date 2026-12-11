// Original class name in notebook: pattern
// Pattern (rows alternate between + and @, row i has i symbols):
// +
// @@
// +++
// @@@@
// +++++
class PatternAlternatingSymbols
{
    public static void main()
    {
        int i, j;
        for(i = 1; i <= 5; i++)
        {
            for(j = 1; j <= i; j++)
            {
                System.out.print(i % 2 == 0 ? "@" : "+");
            }
            System.out.println();
        }
    }
}
