public class BankAccount {
    private int accountNo;
    private String accHolderName;
    private double accBalance;
    private String ifscCode;
    private String password;

    public BankAccount(int accNum,String userName,double balance,String passw) {
        this.accountNo = accNum;
        this.accHolderName = userName;
        this.accBalance = balance;
        this.password = passw;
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

    public boolean validatePassword(String inputPassw) {
        return this.password.equals(inputPassw); 
        // returns true if inputPassw matches Account Password else returns false
    }
}
