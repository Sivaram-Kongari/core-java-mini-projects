package com.corejava.bank.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import javax.security.auth.login.AccountNotFoundException;
import com.corejava.bank.exception.InsufficientBalanceException;
import com.corejava.bank.model.Account;

public class AccountService {

	private List<Account> accounts = new ArrayList<>();
	private final String FILE_NAME = "accounts.dat";

	public void createAccount(Account account) {

		accounts.add(account);
		saveToFile();
	}
	public void deposit(int accNo, double amount) throws AccountNotFoundException {

		Account account = getAccount(accNo);
		account.deposit(amount);
		saveToFile();
	}
	public void withDraw(int accNo, double amount) throws AccountNotFoundException, InsufficientBalanceException {

		Account account = getAccount(accNo);

		if(amount > account.getBalance()) {

			throw new InsufficientBalanceException("InsufficientBalance....");
		}
		account.withdraw(amount);
		saveToFile();
	}
	public void transfer(int fromAcc, int toAcc, double amount) throws AccountNotFoundException, InsufficientBalanceException {

		Account sender = getAccount(fromAcc);
		Account receiver = getAccount(toAcc);

		if(amount > sender.getBalance()) {

			throw new InsufficientBalanceException("Insufficient balance for transfer");
		}
		sender.withdraw(amount);
		receiver.deposit(amount);
		saveToFile();
	}
	public Account getAccount(int accNo) throws AccountNotFoundException {

		for(Account a : accounts) {

			if(a.getAccountNumber() == accNo) {

				return a;
			}
		}
		return null;
	}
	public void listAllAccounts() {

		for(Account acc : accounts) {

			System.out.println(acc);
		}
	}
	public void deleteAccByAccNo(int accNo) throws AccountNotFoundException {

		Account account = getAccount(accNo);
		accounts.remove(account);
		saveToFile();
	}

	public AccountService() {

		loadFromFile();
	}
	private void saveToFile() {

		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){

			oos.writeObject(accounts);
		}
		catch(IOException exception) {

			System.out.println("Error saving data..");
		}
	}
	private void loadFromFile() {

		File file = new File(FILE_NAME);
		if(!file.exists()) return;

		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){

			accounts = (List<Account>) ois.readObject();
		}
		catch(Exception e) {

			System.out.println("Error loading data...");
		}
	}	
}