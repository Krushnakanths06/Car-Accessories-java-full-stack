package com.carparts.model;

public class Order {
    private String name;
    private String address;
    private Integer quantity;
    private String partname;

    // Default constructor
    public Order() {}

    // Constructor
    public Order(String name, String address, Integer quantity, String partname) {
        this.name = name;
        this.address = address;
        this.quantity = quantity;
        this.partname = partname;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getPartname() { return partname; }
    public void setPartname(String partname) { this.partname = partname; }

    @Override
    public String toString() {
        return "Order{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", quantity=" + quantity +
                ", partname='" + partname + '\'' +
                '}';
    }
}