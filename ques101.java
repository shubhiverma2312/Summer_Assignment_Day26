import java.util.*;
import java.util.Random;
class q101
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("LET'S PLAY A NUMBER GUESSING GAME");
        Random rand=new Random();
        int r=rand.nextInt(100)+1;
        System.out.print("Guess a number between 1 to 100 : ");
        int i,c=0;
        for(i=1;;i++)
        {
            int n=sc.nextInt();
            c++;
            if(n<r)
            {
                System.out.print("Try a greater number : ");
            }
            else if(n>r)
            {
                System.out.print("Try a smaller number : ");
            }
            else
            if(n==r)
            {
                System.out.println("YOU GUESSED THE NUMBER IN "+c+" turns");
                System.exit(0);
            }
        }
    }
}