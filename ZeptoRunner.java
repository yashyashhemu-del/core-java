class ZeptoRunner {
public static void main(String[] args) {

        short price = Zepto.getDetail("Seeds");
        System.out.println("Price of one item: " + price);

        short total = Zepto.getDetail("Seeds", price, (short)5);
        System.out.println("Total amount: " + total);
    }