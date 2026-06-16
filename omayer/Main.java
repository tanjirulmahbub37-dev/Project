import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean isAuthenticated = LoginRegistration.loginSystem();

        if (isAuthenticated) {
            Scanner sc = new Scanner(System.in);
            FoodoldCard user = new FoodoldCard(LoginRegistration.loggedInUser, 500);
            int choice;

            System.out.println("\nWelcome, " + LoginRegistration.loggedInUser + "! Your starting balance is 500.");

            do {
                System.out.println("\n====== FOOD CARD MENU ======");
                System.out.println("1. Recharge (Cash)");
                System.out.println("2. Recharge (bKash)");
                System.out.println("3. Buy Food");
                System.out.println("4. Check Balance");
                System.out.println("5. Logout & Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount: ");
                        user.recharge(sc.nextDouble());
                        break;
                    case 2:
                        System.out.print("Enter bKash amount: ");
                        
                        user.payWithBkash(sc.nextDouble()); 
                        break;
                    case 3:
                        user.showMenu();
                        System.out.print("Select item number: ");
                        
                        user.buyFood(sc.nextInt()); 
                        break;
                    case 4:
                        user.checkBalance();
                        break;
                    case 5:
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

            System.out.println("Logged out successfully. Thank you, " + LoginRegistration.loggedInUser + "!");
            sc.close();

        } else {
            System.out.println("System exited.");
        }
    }
}