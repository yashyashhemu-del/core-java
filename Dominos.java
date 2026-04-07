class Dominos {

    // Method 1
    static double orderDetails(String itemName) {
        double itemCost = 0;

        if (itemName == "Paneer Tikka ") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 120;

        } else if (itemName == "Masala Corn ") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 220;

        } else if (itemName == "Chicken Keema ") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 250;

        } else if (itemName == "Veg Extravaganza") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 300;

        } else if (itemName == "Chicken Dominator") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 350;

        } else if (itemName == "Broccoli ") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 280;

        } else if (itemName == "Cheese Burst") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 200;

        } else if (itemName == "Spicy Fiesta ") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 260;

        } else if (itemName == "Mexican Green Wave") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 240;

        } else if (itemName == "Deluxe Veggie") {
            System.out.println("Selected pizza: " + itemName);
            itemCost = 210;

        } else {
            System.out.println("Item not available");
        }

        return itemCost;
    }

    // Method 2
    static double orderDetails(String itemName, double itemCost, int quantity) {
        double totalAmount = 0;

        if (itemName == "Paneer Tikka ") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "<Masala Corn ") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Chicken Keema") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Broccoli") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Chicken Dominator") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Pepper Barbecue") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Cheese Burst") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Spicy Fiesta ") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Mexican Green Wave") {
            totalAmount = itemCost * quantity;

        } else if (itemName == "Deluxe Veggie") {
            totalAmount = itemCost * quantity;

        } else {
            System.out.println("Invalid order");
        }

        return totalAmount;
    }

}