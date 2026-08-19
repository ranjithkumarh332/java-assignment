package restaurant;

public class Order {

    private int orderId;
    private String customername;
    private String foodname;
    private int quantity;
    private double unitprice;
    private double totalamount;

    public Order(
            int orderId,
            String customername,
            String foodname,
            int quantity,
            double unitprice) {

        this.orderId = orderId;
        this.customername = customername;
        this.foodname = foodname;
        this.quantity = quantity;
        this.unitprice = unitprice;
    }

    public void calculateOrderAmount() {
        totalamount = quantity * unitprice;
    }

    public void displayOrderDetails() {

        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Customer name: " + customername);
        System.out.println("Food name: " + foodname);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit price: " + unitprice);
        System.out.println("Total Amount: " + totalamount);
    }
}