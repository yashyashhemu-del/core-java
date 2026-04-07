class ZomatoRunner {
public static void main(String[] args) {
int price = Zomato.checkItem("Veg Pups");
System.out.println("Price for one item: " + price);
int totalPrice = Zomato.checkItem("Veg Pups", price, 5);
System.out.println("Total Price: " + totalPrice);
}
}