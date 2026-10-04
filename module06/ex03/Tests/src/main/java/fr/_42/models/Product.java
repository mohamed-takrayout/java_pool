package fr._42.models;

import java.util.Objects;

public class Product {

    private Long identifier;
    private String name;
    private long price;

    public Product() {

    }

    public Product(Long id, String name, long price) {
        this.identifier = id;
        this.name = name;
        this.price = price;
    }

    public Long getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Long id) {
        this.identifier = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.identifier, this.name, this.price);
    }

    @Override
    public String toString() {
        return "Product [id=" + identifier + ", name=" + name + ", price=" + price + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Product other = (Product) obj;
        if (!Objects.equals(this.identifier, other.getIdentifier())) {
            return false;
        }
        if (this.price != other.price) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }

}
