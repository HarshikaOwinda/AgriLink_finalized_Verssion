package com.s23010260.agrilink2;

public class Product {

    int id;
    String name;
    double price;
    String location;
    String phone;
    String image;

    public Product(int id,
                   String name,
                   double price,
                   String location,
                   String phone,
                   String image) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.location = location;
        this.phone = phone;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public String getImage() {
        return image;
    }
}