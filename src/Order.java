import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    private Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public Product[] getBasket() {
        return basket;
    }

    public void setBasket(Product[] basket) {
        this.basket = basket;
    }

    @Override
    public String toString() {
        return "Клиент: " + customer + ". Корзина: " + Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        if (!Objects.equals(this.customer, order.customer)) {
            return false;
        }
        Product[] thisBasket = this.basket;
        Product[] otherBasket = order.basket;
        if (thisBasket == null && otherBasket == null) {
            return true;
        }
        if (thisBasket == null || otherBasket == null) {
            return false;
        }
        if (thisBasket.length != otherBasket.length) {
            return false;
        }
        for (int i = 0; i < thisBasket.length; i++) {
            Product thisProduct = thisBasket[i];
            Product otherProduct = otherBasket[i];
            if (!Objects.equals(thisProduct, otherProduct)) {
                return false;
            }
        }
        return true;
    }
}
