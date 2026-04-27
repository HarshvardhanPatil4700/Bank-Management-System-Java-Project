import java.util.*;

public class BankServices {
    private List<BankAccount> accounts = new ArrayList<>(); // to store all the bank acc's
    
    // 1. Create an acc
    public void createAccount(int accNo, String name, double amount) {
        accounts.add(new BankAccount(accNo, name, amount));
        System.out.println("Account created successfully!");
    }

    // 2. Finding acc
    public BankAccount findAccount(int accNo) {
        for(BankAccount acc : accounts) {
            if(acc.getAccountNo() == accNo) {
                return acc;
            }
        }
        return null;
    }

    // 3. Deposit amount in acc
    public void deposit(int acc,double amount) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc != null) {
            bankAcc.deposit(amount);
            System.out.println("Amount " + amount + " Rs Deposited Successfully");
            System.out.println("Available balance : " + bankAcc.getAccBalance() + " Rs");
        } else {
            System.out.println("Invalid account number");
        }
    }

    // 4. Withdraw amount from acc
    public void withdraw(int acc,double amount) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc != null && bankAcc.getAccBalance() > amount) {
            bankAcc.withdraw(amount);
            System.out.println("Amount " + amount + " Rs Withdraw Successfully");
            System.out.println("Available balance : " + bankAcc.getAccBalance() + " Rs");
        } else {
            System.out.println("Invalid account number");
        }
    }

    // 5. Check balance of acc
    public void checkAccBalance(int acc) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc != null) {
            System.out.println("Balance : " + bankAcc.getAccBalance() + " Rs");
        } else {
            System.out.println("Invalid account number");
        }
    }

    // 6. View Acc Details :
    public void viewAccDetails(int acc) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc != null) {
            System.out.println("Name : " + bankAcc.getAccHolderName());
            System.out.println("Account Number : " + bankAcc.getAccountNo());
            System.out.println("IFSC code : " + bankAcc.getIfscCode());
        } else {
            System.out.println("Invalid account number. Please Enter valid account number");
        }
    }

    // 7. Close account 
    public void closeAcc(int acc) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc != null) {
            accounts.remove(acc);
            System.out.println("Account closed successfully");
        } else {
            System.out.println("Invalid account number");
        }
    }
}
