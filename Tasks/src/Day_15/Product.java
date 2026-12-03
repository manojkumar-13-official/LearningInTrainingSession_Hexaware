package Day_15;

import java.util.Objects;

class Product
{
    int productId;
    String productName;
    double price;

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj) {
        Product product = (Product) obj;
        return productId == product.productId && price == product.price && productName.equals(product.productName);
    }

}
