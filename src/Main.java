public class Main {
    public static void main(String[] args) {
        Product laptopA = new Product(150, "Ноутбук А", 22990, "Ноутбуки");
        Product tabletX = new Product(151, "Планшет Х", 15990, "Планшеты");
        Product smartphoneS = new Product(152, "Смартфон S", 58900, "Смартфоны");
        Product laptopH = new Product(150, "Ноутбук Н", 31990, "Ноутбуки");
        System.out.println(laptopA);
        System.out.println(tabletX);
        System.out.println(smartphoneS);
        System.out.println(laptopH);
        System.out.println("\nСравнение товаров:");
        System.out.println("laptopA.equals(laptopH) = " + laptopA.equals(laptopH));
        System.out.println("tabletX.equals(smartphoneS) = " + tabletX.equals(smartphoneS));
        Product[] basket1 = {laptopA, smartphoneS};
        Product[] basket2 = {laptopH, smartphoneS};
        Product[] basket3 = {laptopA, smartphoneS};
        Product[] basket4 = {tabletX, laptopH};
        System.out.println("\nЗаказы:");
        Order order1 = new Order("Игорь", basket1);
        System.out.println(order1);
        Order order2 = new Order("Алексей", basket2);
        System.out.println(order2);
        Order order3 = new Order("Игорь", basket3);
        System.out.println(order3);
        Order order4 = new Order("Марина", basket4);
        System.out.println(order4);
        System.out.println("\nСравнение заказов:");
        System.out.println("order1.equals(order2) = " + order1.equals(order2));
        System.out.println("order1.equals(order3) = " + order1.equals(order3));
        System.out.println("order1.equals(order4) = " + order1.equals(order4));
        System.out.println("order2.equals(order3) = " + order2.equals(order3));
        System.out.println("order2.equals(order4) = " + order2.equals(order4));
        System.out.println("order3.equals(order4) = " + order3.equals(order4));
    }
}