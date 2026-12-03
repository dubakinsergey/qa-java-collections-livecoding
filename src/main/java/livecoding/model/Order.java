package livecoding.model;

public class Order {
    private String customer;
    private int amount;
    private boolean paid;

    public Order(String customer, int amount, boolean paid) {
        this.customer = customer;
        this.amount = amount;
        this.paid = paid;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    @Override
    public String toString() {
        return "Order{" +
                "customer='" + customer + '\'' +
                ", amount=" + amount +
                ", paid=" + paid +
                '}';
    }
}