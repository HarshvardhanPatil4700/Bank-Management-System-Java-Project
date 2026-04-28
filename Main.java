import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankServices bank = new BankServices();

        while(true) {
            System.out.println("\n1.Create 2.Authenticate user 3.Deposit 4.Withdraw 5.Check Balance 6.View account details 7.Close account 8.Exit");
            int choice = sc.nextInt();

            switch(choice) {
                case 1 -> {
                    System.out.print("Enter Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Balance: ");
                    double bal = sc.nextDouble();
                    sc.nextLine();                        
                    System.out.print("Set Password: ");
                    String password = sc.nextLine();      

                    bank.createAccount(accNo, name, bal, password);
                }

                case 2 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine(); 
                    System.out.print("Enter Password: ");
                    String inputPassw = sc.nextLine();
                    bank.authenticateUser(accNo, inputPassw);
                }

                case 3 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Password: ");
                    String password = sc.nextLine(); 
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    bank.deposit(accNo, amt, password);
                }

                case 4 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Password: ");
                    String password = sc.nextLine(); 
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    bank.withdraw(accNo, amt, password);
                }

                case 5 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Password: ");
                    String password = sc.nextLine(); 
                    bank.checkAccBalance(accNo, password);
                }

                case 6 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Password: ");
                    String password = sc.nextLine(); 
                    bank.viewAccDetails(accNo, password);
                }

                case 7 -> {
                    System.out.print("Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();                        
                    System.out.print("Password: ");
                    String password = sc.nextLine(); 
                    bank.closeAcc(accNo, password);
                }

                case 8 -> {
                    System.out.println("\nThank you for using our Bank Management System.");
                    System.out.println("Have a great day!");
                    sc.close();                         
                    System.exit(0);
                }

                default -> {
                    System.out.println("Wrong choice eneterd. Try again!");
                }
            }
        }
    }
}