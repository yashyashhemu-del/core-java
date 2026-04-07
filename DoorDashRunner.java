class DoorDashRunner {

    public static void main(String[] args) {

        int price = 0;
        int totalPrice = 0;

        price = DoorDash.checkItem("BurgerMeal");
        System.out.println("Price of BurgerMeal : " + price);
        totalPrice = DoorDash.checkItem("BurgerMeal", price, 2);
        System.out.println("Total price : " + totalPrice);

        price = DoorDash.checkItem("PizzaCombo");
        System.out.println("Price of PizzaCombo : " + price);
        totalPrice = DoorDash.checkItem("PizzaCombo", price, 1);
        System.out.println("Total price : " + totalPrice);

        price = DoorDash.checkItem("SandwichMeal");
        System.out.println("Price of SandwichMeal : " + price);
        totalPrice = DoorDash.checkItem("SandwichMeal", price, 3);
        System.out.println("Total price : " + totalPrice);

    }
}