//Step 1
public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
//Step 2
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getCategory(){
        return category;
    }
    public double getPrice(){
        return price;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setCategory(String category){
        this.category = category;
    }
    public void setPrice(double price){
        this.price = price;
    }
//Step 3
    public Product() {
        this.id = idGenerator++;
    }

    public Product(String name, String category, double price) {
        this.id = idGenerator++;
        this.name = name;
        this.category = category;
        this.price = price;
    }
//Step 4
    private static int idGenerator = 1;
//Step 5
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;
    }
}
