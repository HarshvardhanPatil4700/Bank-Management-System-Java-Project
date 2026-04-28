import java.util.*;

public class BankServices {
    private List<BankAccount> accounts = new ArrayList<>(); // to store all the bank acc's
    
    // 1. Create an acc
    public void createAccount(int accNo, String name, double balance,String passw) {
        accounts.add(new BankAccount(accNo, name, balance, passw));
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

    // 3. Authenticate user 
    public BankAccount authenticateUser(int accNo,String passw) {
        BankAccount bankAcc = findAccount(accNo);
        if(bankAcc == null) {
            System.out.println("Account not found");
            return null;
        } 
        if(!bankAcc.validatePassword(passw)) {
            System.out.println("Incorrect Password");
            return null;
        }else {
            System.out.println("Correct password entered!");
            return bankAcc;
        }
    }

    // 4. Deposit amount in acc
    public void deposit(int acc,double amount,String inputPassw) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc.validatePassword(inputPassw)) {
            if(bankAcc != null) {
                bankAcc.deposit(amount);
                System.out.println("Amount " + amount + " Rs Deposited Successfully");
                System.out.println("Available balance : " + bankAcc.getAccBalance() + " Rs");
            }
        }  else {
            System.out.println("Invalid deatils entered");
        }
    }

    // 5. Withdraw amount from acc
    public void withdraw(int acc,double amount,String inputPassw) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc.validatePassword(inputPassw)) {
            // if(bankAcc != null && bankAcc.getAccBalance() > amount) {
            if(bankAcc.getAccBalance() > amount) {
                bankAcc.withdraw(amount);
                System.out.println("Amount " + amount + " Rs Withdraw Successfully");
                System.out.println("Available balance : " + bankAcc.getAccBalance() + " Rs");
            } 
        } else {
            System.out.println("Invalid details enetered");
        }
    }

    // 6. Check balance of acc
    public void checkAccBalance(int acc,String inputPassw) {
        BankAccount bankAcc = findAccount(acc);
        if(bankAcc.validatePassword(inputPassw)) {
            // if(bankAcc != null) {
            //     System.out.println("Balance : " + bankAcc.getAccBalance() + " Rs");
            // } else {
            //     System.out.println("Invalid account number");
            // }
            System.out.println("Balance : " + bankAcc.getAccBalance() + " Rs");
        } else {
            System.out.println("Invalid details enetered");
        }
    }

    // 7. View Acc Details :
    public void viewAccDetails(int acc, String inputPassw) {
        // BankAccount bankAcc = findAccount(acc);
        // if(bankAcc != null) {
        //     System.out.println("Name : " + bankAcc.getAccHolderName());
        //     System.out.println("Account Number : " + bankAcc.getAccountNo());
        //     System.out.println("IFSC code : " + bankAcc.getIfscCode());
        // } else {
        //     System.out.println("Invalid account number. Please Enter valid account number");
        // }public void viewAccDetails(int acc, String inputPassw) {

        BankAccount bankAcc = findAccount(acc);
        if (bankAcc == null) {
            System.out.println("Invalid account number. Please enter a valid account number.");
            return;
        }
        if (!bankAcc.validatePassword(inputPassw)) {
            System.out.println("Incorrect password. Access denied.");
            return;
        }
        // Only reaches here if account exists AND password is correct
        System.out.println("Name : " + bankAcc.getAccHolderName());
        System.out.println("Account Number : " + bankAcc.getAccountNo());
        System.out.println("IFSC code : " + bankAcc.getIfscCode());
    }

    // 8. Close account 
    public void closeAcc(int acc,String inputPassw) {
        BankAccount bankAcc = findAccount(acc);
        // if(bankAcc != null) {
        //     accounts.remove(acc);
        //     System.out.println("Account closed successfully");
        // } else {
        //     System.out.println("Invalid account number");
        // }
        if (bankAcc == null) {
            System.out.println("Invalid account number.");
            return;
        }
        if (!bankAcc.validatePassword(inputPassw)) {
            System.out.println("Incorrect password. Cannot close account.");
            return;
        }
        accounts.remove(bankAcc);   
        System.out.println("Account closed successfully.");
    }
}
