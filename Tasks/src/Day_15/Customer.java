package Day_15;

import java.util.Objects;

class Customer
{
    int customerId;
    String customerName;
    String city;

    public Customer(int customerId, String customerName, String city) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.city = city;
    }

    @Override
    public boolean equals(Object obj) {
        Customer customer = (Customer) obj;
        return customerId == customer.customerId && Objects.equals(customerName, customer.customerName) && Objects.equals(city, customer.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId, customerName, city);
    }
}