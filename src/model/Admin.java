package model;

public class Admin extends User {
    public Admin(int id, String name, String email, String password){
        super(id, name, email, password);
    }
    public void addProduct(Product product){
        // code to add product
    }
    public void removeProduct(Product product){
        // code to remove product
    }
    @Override
    public String toString() {
        return "Admin []";
    }
    public void updateProduct(Product product){
        // code to update product
    }
    public Admin() {
    }
    @Override
    void displayMenu() {
        // code to display admin menu
        System.out.println("Admin Menu:");
        System.out.println("1. Add Product");
        System.out.println("2. Remove Product");
        System.out.println("3. Update Product");
        System.out.println("4. View Products");
    }
    


}
