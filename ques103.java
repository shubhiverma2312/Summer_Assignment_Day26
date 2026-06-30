import java.util.Scanner;
public class q103
{
    private static double balance = 10000.0; // initial balance
    private static int pin = 1234; // default PIN
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        System.out.println("Welcome to Simple ATM");
        
        if (!authenticate())
        {
            System.out.println("Too many wrong attempts. Card blocked.");
            return;
        }

        int choice;
        do
        {
            showMenu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    System.out.println("Thank you for using ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);
    }

    private static boolean authenticate()
    {
        int attempts = 3;
        while (attempts > 0)
        {
            System.out.print("Enter your 4-digit PIN: ");
            int enteredPin = sc.nextInt();
            if (enteredPin == pin)
            {
                System.out.println("Login successful!");
                return true;
            } else
            {
                attempts--;
                System.out.println("Wrong PIN. Attempts left: " + attempts);
            }
        }
        return false;
    }

    private static void showMenu()
    {
        System.out.println("\n--- ATM Menu ---");
        System.out.println("1: Check Balance");
        System.out.println("2: Deposit");
        System.out.println("3: Withdraw");
        System.out.println("4: Exit");
    }

    private static void checkBalance()
    {
        System.out.println("Your current balance: ₹" + balance);
    }

    private static void deposit()
    {
        System.out.print("Enter amount to deposit: ₹");
        double amount = sc.nextDouble();
        if (amount > 0)
        {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
            checkBalance();
        } else
        {
            System.out.println("Invalid amount. Must be > 0.");
        }
    }

    private static void withdraw()
    {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance)
        {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
            checkBalance();
        }
        else if (amount > balance)
        {
            System.out.println("Insufficient balance.");
        } else
        {
            System.out.println("Invalid amount. Must be > 0.");
        }
    }
}