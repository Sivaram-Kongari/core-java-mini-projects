package com.corejava.bank;

import java.util.Scanner;
import javax.security.auth.login.AccountNotFoundException;
import com.corejava.bank.exception.InsufficientBalanceException;
import com.corejava.bank.model.Account;
import com.corejava.bank.service.AccountService;

public class MainBank {

	public static void main(String[] args) throws AccountNotFoundException, InsufficientBalanceException {

		Scanner sc = new Scanner(System.in);
		AccountService accountService = new AccountService();

		while(true) {

			System.out.println("\n--- BankAccount Simulator ---");
			System.out.println("1. Create Account");
			System.out.println("2. Deposit");
			System.out.println("3. Withdraw");
			System.out.println("4. Transfer");
			System.out.println("5. Check Balance");
			System.out.println("6. List All Accounts");
			System.out.println("7. DeleteAcc");
			System.out.println("8. Exit");

			System.out.println("Enter choice : ");
			int choice = sc.nextInt();

			switch(choice) {

			case 1:
				System.out.println("Enter accNo : ");
				int accNo = sc.nextInt();
				System.out.println("Enter accName : ");
				String accName = sc.next(); 
				System.out.println("Enter Initial balance : ");
				double bal = sc.nextDouble();

				accountService.createAccount(new Account(accNo, accName, bal));
				System.out.println("Account created successfully...");
				break;

			case 2:
				System.out.println("Enter accNo : ");
				int accno = sc.nextInt();
				System.out.println("Enter depositAmount : ");
				double depositAmount = sc.nextDouble();
				accountService.deposit(accno, depositAmount);
				System.out.println("Amount deposited successfully");
				break;

			case 3:
				System.out.println("Enter accNo : ");
				int acc = sc.nextInt();
				System.out.println("Enter withDrwaAmount : ");
				double withDrwaAmount = sc.nextDouble();
				accountService.withDraw(acc, withDrwaAmount);
				System.out.println("Amount withdraw successfully..");
				break;

			case 4:
				System.out.println("Enter fromAccNo : ");
				int fromAccNo = sc.nextInt(); 
				System.out.println("Enter toAccNo : ");
				int toAccNo = sc.nextInt();
				System.out.println("Enter transfer amount : ");
				double transferAmount = sc.nextDouble();

				accountService.transfer(fromAccNo, toAccNo, transferAmount);
				System.out.println("Amount transfered successfully");
				break;

			case 5:
				System.out.println("Enter accNo : ");
				int accNum = sc.nextInt();
				Account account = accountService.getAccount(accNum);
				System.out.println(account);
				break;

			case 6:

				accountService.listAllAccounts();
				break;

			case 7:
				System.out.println("Enter accNo : ");
				int accountNo = sc.nextInt();
				accountService.deleteAccByAccNo(accountNo);
				System.out.println("Account deleted successfully");
				break;

			case 8:
				System.out.println("Exiting....!");
				System.exit(0);

			default : System.out.println("Invalid choice.........!");

			}
		}
	}
}