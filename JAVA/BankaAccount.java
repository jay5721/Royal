import java.util.Scanner;

class BankAccount
{
	int accountBalance = 25000;
	Scanner sc = new Scanner(System.in);
	
	void deposit()
	{
		System.out.print("Enter Amount to be deposited : ");
		int amount = sc.nextInt();
		
		accountBalance += amount;
		System.out.println(amount  + " deposited Successfully..\n");
	}
	
	void withdraw()
	{
		System.out.print("Enter Amount to be withdrawn : ");
		int amount = sc.nextInt();
		
		if(amount <= accountBalance-100 && amount > 100)
		{
			accountBalance -= amount;
			System.out.println(amount  + " withdrawn Successfully..\n");
		}
		else 
		{
			System.out.println("Enter proper amount to be withdraw..\n");
		}
	}
	
	void displayCurrentBalance()
	{
		System.out.println("Current Balance in your account is " + accountBalance);
	}
}

class SavingsAccount extends BankAccount
{
	void minimumBalance()
	{
		if(accountBalance <= 100)
		{
			System.out.println("Your are below your balance limit ...");
		}
		else
		{
			withdraw();
		}
	}
}

public class JavaH
{
	public static void main(String [] args)
	{
		int choice = 0;
		SavingsAccount sa = new SavingsAccount();
		Scanner sc = new Scanner(System.in);
		
		while(choice != 4)
		{
			System.out.println("1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit");
			System.out.print("Enter Your Choice : ");
			choice = sc.nextInt();
			switch(choice)
			{
				case 1 : sa.deposit();
						 break;
				case 2 : sa.minimumBalance();
						 break;
				case 3 : sa.displayCurrentBalance();
						 break;
				case 4 : System.out.println("Exiting From Bank.....Thanks for Visit...");
						 break;
				default : System.out.println("Try Again..\n");
			}
		}
	}
}