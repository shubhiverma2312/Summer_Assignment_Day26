import java.util.*;
class q102
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the age : ");
        int age=sc.nextInt();
        if(age>=18)
            System.out.println("ELIGIBLE FOR VOTING");
        else
            System.out.println("NOT ELIGIBLE FOR VOTING");
    }
}