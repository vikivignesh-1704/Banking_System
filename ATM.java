package bank_system;

import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		double balance=5000;
		String[] transactions=new String[5];
		
		int tlindex=0;
		
		while(true) {
			System.out.println();
			System.out.println("In ATM Menu");
			System.out.println("1.Check Balance");
			System.out.println("2.Deposit");
			System.out.println("3.Withdraw");
			System.out.println("4.View Mini Statement");
			System.out.println("5.Exit");
			System.out.println();
			System.out.print("Enter your Choice: ");
			
			int choice=sc.nextInt();
			
			switch(choice) {
			
			case 1:
				System.out.println("CURRENT BALANCE: "+balance);
				break;
			case 2:
				System.out.print("Enter amount to deposit: ");
				double amt=sc.nextDouble();
				if(amt<=0) {
					System.out.println("Invalid amount");
				}else {
					balance=balance+amt;
					transactions[tlindex%5]=("Deposit rupess: "+amt);
					tlindex ++;
					System.out.println("Deosited Successfully.Updated balance: "+balance);
					
				}
				break;
			case 3:
				System.out.print("Enter amount to withdraw: ");
				double withamt=sc.nextDouble();
				if(withamt<=0) {
					System.out.println("Invalid amount: ");
				}else {
					balance=balance-withamt;
					transactions[tlindex % 5]=("withdraw amount:"+ withamt);
					tlindex ++;
					System.out.println("Withdrawal Successfull, Remaining Balance: "+balance);
				}
				break;
			case 4:
				System.out.println("Mini Statement");
				boolean empty=true;
				for(int i=0;i<5;i++) {
					if(transactions[i]!=null) {
						System.out.println((i+1)+"."+transactions[i]);
						empty=false;
					}
				}
				if(empty) {
					System.out.println("NO TRANSACTION YET");
				}
				break;
			case 5:
				System.out.println("THANK YOU FOR USING ATM");
				System.exit(0);
				break;
				default:
					System.out.println("Invalid Choice");
			}
			
		}

	}

}
