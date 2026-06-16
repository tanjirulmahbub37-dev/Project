public class FoodCard {
    public String name;
    public double balance;

    public final double VAT_RATE = 0.15; 
    public final double COMBO_DISCOUNT_RATE = 0.10; 

    public FoodCard(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void recharge(double amount) {
        balance += amount;
    }

    
    public void payWithBkash(double amount) {
        balance += amount;
    }

    public String buyFood(int choice) {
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
            default: return "Invalid Choice";
        }

        double discount = isCombo ? (price * COMBO_DISCOUNT_RATE) : 0;
        double discountedPrice = price - discount;
        double vat = discountedPrice * VAT_RATE;
        double totalPrice = discountedPrice + vat;

        if (balance >= totalPrice) {
            balance -= totalPrice;
            StringBuilder sb = new StringBuilder();
            sb.append("--- INVOICE ---\n");
            sb.append("Item: ").append(item).append("\n");
            sb.append("Regular Price: ").append(price).append(" TK\n");
            if (isCombo) {
                sb.append("Combo Discount (10%): -").append(discount).append(" TK\n");
                sb.append("Discounted Price: ").append(discountedPrice).append(" TK\n");
            }
            sb.append("VAT (15%): ").append(vat).append(" TK\n");
            sb.append("Total Paid: ").append(totalPrice).append(" TK\n");
            sb.append("Remaining Balance: ").append(balance).append(" TK");
            return sb.toString();
        } else {
            return "Insufficient balance!\nTotal bill with VAT is " + totalPrice + " TK.\nYour Balance: " + balance + " TK.";
        }
    }
}