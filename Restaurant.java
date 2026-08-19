package restaurant;

public class Restaurant {

    private int restid = 15;
    private String name;
    private String address;
    private String food1;
    private String food2;
    private String food3;
    private double price1;
    private double price2;
    private double price3;

    public Restaurant(
            int restid,
            String n,
            String a,
            String f1,
            String f2,
            String f3,
            double p1,
            double p2,
            double p3) {

        setRestId(restid);

        name = n;
        address = a;
        food1 = f1;
        food2 = f2;
        food3 = f3;
        price1 = p1;
        price2 = p2;
        price3 = p3;
    }

    public void displayRestaurantDetails() {

        System.out.println("\nRestaurant Id: " + restid);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Food1: " + food1);
        System.out.println("Price1: " + price1);
        System.out.println("Food2: " + food2);
        System.out.println("Price2: " + price2);
        System.out.println("Food3: " + food3);
        System.out.println("Price3: " + price3);
    }

    public void setRestId(int restid) {

        if (restid > 0) {
            this.restid = restid;
        }
    }

    public int getRestId() {
        return restid;
    }
}