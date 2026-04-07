class Zepto {

    static short getDetail(String itemName) {
        short itemPrice = 0;

        if (itemName == "Masala Powder") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 200;

        } else if (itemName == "Bread") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 40;

        } else if (itemName == "Vegetables") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 100;

        } else if (itemName == "Rice") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 120;

        } else if (itemName == "Seeds") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 150;

        } else if (itemName == "Sugar") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 45;

        } else if (itemName == "Salt") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 20;

        } else if (itemName == "Dryfruits") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 799;

        } else if (itemName == "Shampoo") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 90;

        } else if (itemName == "Biscuits") {
            System.out.println("Item selected: " + itemName);
            itemPrice = 30;

        } else {
            System.out.println("Item not available");
        }

        return itemPrice;
    }

    static short getDetail(String itemName, short itemPrice, short quantity) {
        short totalAmount = 0;

        if (itemName == "Masala Powder") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Bread") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Vegetables") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Rice") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Seeds") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Sugar") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Salt") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Dryfruits") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Shampoo") {
            totalAmount = (short)(itemPrice * quantity);

        } else if (itemName == "Biscuits") {
            totalAmount = (short)(itemPrice * quantity);

        } else {
            System.out.println("Invalid item");
        }

        return totalAmount;
    }

}