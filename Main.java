public class Main {
    public static void main(String[] args) {
        Block<Book> bookBlock = new Block<>();
        Block<Phone> phoneBlock = new Block<>();
        Block<Food> foodBlock = new Block<>();

        Book book1 = new Book("C++ Programming", "Bjarne Stroustrup");
        bookBlock.addItem(book1);


        Phone phone1 = new Phone("Apple", "iPhone 13");
        phoneBlock.addItem(phone1);


        Food food1 = new Food("Pizza", "2025-12-31");
        foodBlock.addItem(food1);

        System.out.println("Information from Book Block:");
        bookBlock.displayInfo();

        System.out.println("\nInformation from Phone Block:");
        phoneBlock.displayInfo();

        System.out.println("\nInformation from Food Block:");
        foodBlock.displayInfo();
    }
}
