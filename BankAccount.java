public class BankAccount {
    private int accountNo;
    private String accHolderName;
    private double accBalance;
    private String ifscCode;

    public BankAccount(int accNum,String userName,double balance) {
        this.accountNo = accNum;
        this.accHolderName = userName;
        this.accBalance = balance;
    }

    public int getAccountNo() {
        return this.accountNo;
    }
    public String getAccHolderName() {
        return this.accHolderName;
    }
    public double getAccBalance() {
        return this.accBalance;
    }

    public void deposit(double amount) {
        accBalance += amount;
    }

    public void withdraw(double amount) {
        if(accBalance > amount) {
            accBalance -= amount;
        } else{ 
            System.err.println("Insufficient Balance");
        }
    }    

    public String getIfscCode() {
        return ifscCode;
    }
}
