class Product {

    private double price;
    private int stock;

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        }
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public static void main(String[] args) {

        Product p = new Product();

        p.setPrice(150.50);
        p.setStock(20);

        System.out.println(p.getPrice());
        System.out.println(p.getStock());

        p.setPrice(-50);
        p.setStock(-5);

        System.out.println(p.getPrice());
        System.out.println(p.getStock());
    }
}
