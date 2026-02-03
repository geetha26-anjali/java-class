class Book {
    String title;
    String author;
    double price;
    void displayDetails() {
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price  : " + price);
        System.out.println("---------------------");
    }
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Basics";
        b1.author = "James Gosling";
        b1.price = 450;

        Book b2 = new Book();
        b2.title = "Python Made Easy";
        b2.author = "Guido van Rossum";
        b2.price = 500;

        Book b3 = new Book();
        b3.title = "C Programming";
        b3.author = "Dennis Ritchie";
        b3.price = 400;

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
    }
}

