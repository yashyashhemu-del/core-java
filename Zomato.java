class Zomato {
static int checkItem(String foodItem) {
int price = 0;
if ("Mutton Biryani".equals(foodItem)) {
price = 300;
} else if ("Egg Rice".equals(foodItem)) {
price = 50;
} else if ("Chicken Kabab".equals(foodItem)) {
price = 120;
} else if ("Veg Pups".equals(foodItem)) {
price = 20;
} else if ("Burger".equals(foodItem)) {
price = 80;
} else if ("Palav".equals(foodItem)) {
price = 150;
} else if ("Idli".equals(foodItem)) {
price = 50;
} else if ("Sandwich".equals(foodItem)) {
price = 70;
} else if ("Momos".equals(foodItem)) {
price = 120;
} else if ("Mushroom Biryani".equals(foodItem)) {
price = 170;
} else if ("Dosa".equals(foodItem)) {
price = 60;
} else if ("Puri".equals(foodItem)) {
price = 50;
} else if ("Curd Rice".equals(foodItem)) {
price = 30;
} else if ("Ice Cream".equals(foodItem)) {
price = 40;
} else if ("7Up".equals(foodItem)) {
price = 30;
} else {
System.out.println("Item not found");
return 0;
}
System.out.println("Food Item: " + foodItem);
System.out.println("Price: " + price);
return price;
}
static int checkItem(String foodItem, int price, int quantity) {
int totalPrice = 0;
if ("Mutton Biryani".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Egg Rice".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Chicken Kabab".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Veg Pups".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Burger".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Palav".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Idli".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Sandwich".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Momos".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Mushroom Biryani".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Dosa".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Puri".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Curd Rice".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("Ice Cream".equals(foodItem)) {
totalPrice = price * quantity;
} else if ("7 Up".equals(foodItem)) {
totalPrice = price * quantity;
} else {
return 0;
}
return totalPrice;
}
}