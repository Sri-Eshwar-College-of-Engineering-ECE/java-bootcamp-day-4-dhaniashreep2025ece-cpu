package clinic;

public class car {

    String brand;
    String price;
    static String company = "ABC Company";

    void display() {
        System.out.println("Company: " + company +
                           " | Car Brand: " + brand +
                           " | Car Price: " + price);
    }

    public static void main(String[] args) {

        car car1 = new car();
        car1.brand = "Maruti";
        car1.price = "20 Lakhs";
        car1.display();

        car car2 = new car();
        car2.brand = "Renault";
        car2.price = "10 Lakhs";
        car2.display();

        car car3 = new car();
        car3.brand = "Audi";
        car3.price = "50 Lakhs";
        car3.display();
    }
}