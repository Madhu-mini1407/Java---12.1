import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        boolean infiniteloop = true;
        double[] accountbalance = new double[1000];
        String[] accountname = new String[1000];
        int option, size = 100;

        Scanner sc =  new Scanner(System.in);
        while (infiniteloop) {
            System.out.println("Welcome to Codingal Banking Services");
            System.out.println("Banking Menu");
            System.out.println("Select any one option from below,");
            System.out.println("1. Add Customer");
            System.out.println("2. Change Customer Name");
            System.out.println("3. Check Account Balance");
            System.out.println("4. Update Account Balance");
            System.out.println("5. Summary of all accounts");
            System.out.println("6. Quit");
            System.out.println("Enter ur option to proceed ahead !");
            option = sc.nextInt();
            if (option==1){
                System.out.println("\n Add Customer \n Menu->");
                sc.nextLine();
                System.out.println("\n Enter Customer Name:");
                String name = sc.nextLine();
                accountname[size] = name;
                System.out.println("Enter Opening Balance Amount : ");
                double amt = sc.nextDouble();
                accountbalance[size] = amt;

                System.out.println("Account created successfully.\n");
                System.out.println("Account details:- \n");
                System.out.println("Account Number: " + (size));
                System.out.println("Account name:" + accountname[size]);
                System.out.println("Account balance:" + accountbalance[size] + "Rs\n");
                System.out.println("=======================");
                size = size + 1;

            }else if (option ==2){
                System.out.println("\n Change customer name menu");
                System.out.println("\n Enter ur account number: ");
                int accountindex;
                String temp;

                accountindex = sc.nextInt();
                sc.nextLine();
                if (accountindex > size){
                    System.out.println("Account doesn't exist..");
                    System.out.println("Terminating...");

                }else {
                    temp = accountname[accountindex];
                    System.out.println("enter the new name: ");
                    String name = sc.nextLine();
                    accountname[accountindex] = name;
                    System.out.println("Name is successfully updated from " + temp + "to" + name + ".\n");
                }
                System.out.println("====================================");
            }else if(option == 3) {
                System.out.println("\n Check account balance menu");
                System.out.println("\n Enter ur account number: ");
                int accountindex;
                accountindex = sc.nextInt();
                if (accountindex > size){
                    System.out.println("Account doesn't exist..");
                    System.out.println("Terminating...");
                } else {
                    System.out.println(
                        accountname[accountindex] + "ur balance is" + accountbalance[accountindex] + "Rs."
                    );
                }
                System.out.println("=====================================");
            } else if (option ==4){
                System.out.println("\nUpdate account balance menu");
                System.out.println(("\n Enter ur account number:"));
                int accountindex;
                accountindex = sc.nextInt();
                if (accountindex > size) {
                    System.out.println("Account doesn't exist");
                    System.out.println("Terminating.....");
                } else {
                    System.out.println("Enter the amt to be deposited: ");
                    double amt = sc.nextDouble();
                    accountbalance[accountindex] += amt;
                    System.out.println(accountname[accountindex] + "ur updated balance is: " + accountbalance[accountindex]  + "Rs.\n");
                }
                System.out.println("=====================================");
            }else if (option == 5){
                System.out.println("Accounts registered\n");
                for (int i = 100; i < size; i++){
                    System.out.println("Account number:" + i + ", name:" + accountname[i] + ",balance:" + accountbalance[i] + "Rs.\n");
                }
                System.out.println("=====================================");
            }else if (option==6){
                System.out.println("Terminating........");
                System.out.println("Developed & Managed by Prateeksha");
                System.out.println("Built with 🩵 in India");
                infiniteloop = false;
            }else{
                System.out.println("\n Invalid input.");
                System.out.println("Terminating...");
                System.out.println("Developed & managed by Prateeksha");
                System.out.println("Built with 🩵 in India");
                System.exit(0);
            }
        }
        sc.close();
    }
}