public class Main {
    public static void main(String[] args){
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Keyboard");
        products[0].setCategory("Accessories");
        products[0].setPrice(38000.0);

        products[1] = new Product("Wireless Mouse", "Accessories", 19500.0);

        products[2] = new Product();
        products[2].setName("Video card");
        products[2].setCategory("Peripherals");
        products[2].setPrice(450000.0);

        products[3] = new Product("RAM", "Peripherals", 137550.0);
        products[4] = new Product("Gaming chair", "Furniture", 86250.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();

        for(int i = 0; i < 5; i++){
            System.out.println(products[i].toString());
        }
    }
}
