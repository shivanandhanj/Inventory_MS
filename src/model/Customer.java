package model;

import java.util.*;
public class Customer extends User {
    private Cart cart;
    private List<Order> orders;
    public Customer() {
    this.orders=new ArrayList<>();
    this.cart=new Cart();
    }
    public Customer(int id, String name, String email, String password, Cart cart, List<Order> orders) {
        super(id, name, email, password);
        this.cart = cart;
        this.orders = orders;
    }
    public Cart getCart() {
        return cart;
    }
    public List<Order> getOrders() {
        return orders;
    }
    public void setCart(Cart cart) {
        this.cart = cart;
    }
    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
    @Override
    public String toString() {
        return super.toString()+"Customer [cart=" + cart + ", orders=" + orders + "]";
    }
    @Override
    void displayMenu() {
        // code to display customer menu
        System.out.println("Customer Menu:");   
        System.out.println("1. View Products");
        System.out.println("2. Add Product to Cart");
        System.out.println("3. Remove Product from Cart");
        System.out.println("4. View Cart");
        System.out.println("5. Place Order");
    }            
    

    

    
    

    

}
