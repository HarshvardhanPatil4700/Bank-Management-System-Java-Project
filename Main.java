import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankServices bank = new BankServices();

        while(true) {
            System.out.println("\n1.Create 2.Deposit 3.Withdraw 4.Check Balance 5.View account details 6.Close account 7.Exit");
            int choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.print("Enter Acc No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Balance: ");
                    double bal = sc.nextDouble();

                    bank.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Acc No: ");
                    accNo = sc.nextInt();
                    System.out.print("Amount: ");
                    double amt = sc.nextDouble();
                    bank.deposit(accNo, amt);
                    break;

                case 3:
                    System.out.print("Acc No: ");
                    accNo = sc.nextInt();
                    System.out.print("Amount: ");
                    amt = sc.nextDouble();
                    bank.withdraw(accNo, amt);
                    break;

                case 4:
                    System.out.print("Acc No: ");
                    accNo = sc.nextInt();
                    bank.checkAccBalance(accNo);
                    break;

                case 5:
                    System.out.print("Acc No: ");
                    accNo = sc.nextInt();
                    bank.viewAccDetails(accNo);
                    break;

                case 6:
                    System.out.print("Acc No: ");
                    accNo = sc.nextInt();
                    bank.closeAcc(accNo);
                    break;

                case 7:
                    System.out.println("\nThank you for using our Bank Management System.");
                    System.out.println("Have a great day!");
                    System.exit(0);
            }
        }
    }
}