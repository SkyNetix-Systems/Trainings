class CoffeeOrder {
    static final String SHOP_NAME = " Bean & Brew";
    private static int totalOrders;

    private String drinkName;

    CoffeeOrder(String drinkName) {
        this.drinkName = drinkName;
        totalOrders += 1;
    }

    void printReceipt() {
        System.out.println(drinkName + " from " + SHOP_NAME);
    }

    static int getTotalOrders() {
        return totalOrders;
    }
}

public class CoffeeShop {
    static void main() {
        CoffeeOrder latte = new CoffeeOrder("Caramel Latte");
        CoffeeOrder mocha = new CoffeeOrder("Dark Mocha");

        latte.printReceipt();
        mocha.printReceipt();

        System.out.println("Total order: " + CoffeeOrder.getTotalOrders());
        System.out.println("Shop name: " + CoffeeOrder.SHOP_NAME);
    }
}
