public class FoodoldCard {

    public String name;
    public double balance;

    public final double VAT_RATE = 0.15; 
    
    public final double COMBO_DISCOUNT_RATE = 0.10; 

    FoodoldCard(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void recharge(double amount) {
        balance += amount;
        System.out.println("Recharged: " + amount + " TK | New balance: " + balance + " TK");
    }

    void payWithBkash(double amount) {
        double vat = amount * VAT_RATE;
        double totalDeduct = amount + vat;

        if (balance >= totalDeduct) {
            balance -= totalDeduct;
            System.out.println("Payment via bKash: " + amount + " TK | VAT (15%): " + vat + " TK | Total Deducted: " + totalDeduct + " TK | New balance: " + balance + " TK");
        } else {
            System.out.println("Insufficient balance to pay via bKash! Total bill with VAT is " + totalDeduct + " TK.");
        }
    }

    void showMenu() {
        System.out.println("\n--- FOOD MENU ---");
        System.out.println("1. Burger - 50       2. Pizza - 80       3. Sandwich - 40");
        System.out.println("4. Pasta - 70        5. Fries - 30       6. Hot Dog - 60");
        System.out.println("7. Chicken Roll - 55 8. Beef Roll - 65   9. Shawarma - 90");
        System.out.println("10. Noodles - 50     11. Fried Rice - 75 12. Chicken Wings - 85");
        System.out.println("13. Ice Cream - 35   14. Soft Drink - 20 15. Coffee - 25");
        System.out.println("16. Tea - 15         17. Cake - 45       18. Donut - 30");
        System.out.println("19. Salad - 40       20. Juice - 35");

        System.out.println("\n--- COMBO OFFERS (10% Discount Available!) ---");
        System.out.println("21. Burger + Fries + Drink - 90");
        System.out.println("22. Pizza + Soft Drink - 95");
        System.out.println("23. Pasta + Garlic Bread + Coffee - 120");
        System.out.println("24. Sandwich + Juice - 70");
        System.out.println("25. Fried Rice + Chicken Fry - 130");
        System.out.println("26. Noodles + Chicken Wings - 125");
        System.out.println("27. Shawarma + Soft Drink - 105");
        System.out.println("\n* Note: 15% VAT will be added. 10% Discount applies ONLY to Combo Offers (21-27).");
    }

    void buyFood(int choice) {
        double price = 0;
        String item = "";
        
        boolean isCombo = false; 

        switch (choice) {
            case 1: price = 50; item = "Burger"; break;
            case 2: price = 80; item = "Pizza"; break;
            case 3: price = 40; item = "Sandwich"; break;
            case 4: price = 70; item = "Pasta"; break;
            case 5: price = 30; item = "Fries"; break;
            case 6: price = 60; item = "Hot Dog"; break;
            case 7: price = 55; item = "Chicken Roll"; break;
            case 8: price = 65; item = "Beef Roll"; break;
            case 9: price = 90; item = "Shawarma"; break;
            case 10: price = 50; item = "Noodles"; break;
            case 11: price = 75; item = "Fried Rice"; break;
            case 12: price = 85; item = "Chicken Wings"; break;
            case 13: price = 35; item = "Ice Cream"; break;
            case 14: price = 20; item = "Soft Drink"; break;
            case 15: price = 25; item = "Coffee"; break;
            case 16: price = 15; item = "Tea"; break;
            case 17: price = 45; item = "Cake"; break;
            case 18: price = 30; item = "Donut"; break;
            case 19: price = 40; item = "Salad"; break;
            case 20: price = 35; item = "Juice"; break;
            
            
            case 21: price = 90; item = "Combo 1 (Burger+Fries+Drink)"; isCombo = true; break;
            case 22: price = 95; item = "Combo 2 (Pizza+Drink)"; isCombo = true; break;
            case 23: price = 120; item = "Combo 3 (Pasta+Bread+Coffee)"; isCombo = true; break;
            case 24: price = 70; item = "Combo 4 (Sandwich+Juice)"; isCombo = true; break;
            case 25: price = 130; item = "Combo 5 (Rice+Chicken)"; isCombo = true; break;
            case 26: price = 125; item = "Combo 6 (Noodles+Wings)"; isCombo = true; break;
            case 27: price = 105; item = "Combo 7 (Shawarma+Drink)"; isCombo = true; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        
        double discount = 0;
        if (isCombo) {
            discount = price * COMBO_DISCOUNT_RATE;
        }

        double discountedPrice = price - discount;
        double vat = discountedPrice * VAT_RATE;
        double totalPrice = discountedPrice + vat;

        if (balance >= totalPrice) {
            balance -= totalPrice;
            System.out.println("\n--- INVOICE ---");
            System.out.println("Item: " + item);
            System.out.println("Regular Price: " + price + " TK");
            if (isCombo) {
                System.out.println("Combo Discount (10%): -" + discount + " TK");
                System.out.println("Discounted Price: " + discountedPrice + " TK");
            }
            System.out.println("VAT (15%): " + vat + " TK");
            System.out.println("Total Paid (with VAT): " + totalPrice + " TK");
            System.out.println("Remaining Balance: " + balance + " TK");
            System.out.println("----------------");
        } else {
            System.out.println("Insufficient balance! Total bill with VAT is " + totalPrice + " TK. Please recharge.");
        }
    }

    void checkBalance() {
        System.out.println(name + "'s Current Balance: " + balance + " TK");
    }
}