public class Book {
    static int totalBooks;
    String title;
    String author;
    String isbn;
    boolean isBorrowed;

    static {
        totalBooks = 0;
    }
    {
        totalBooks++;
    }

    Book(String title, String author,String isbn){
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
    Book(String isbn){
        this("Unknown","Unknown",isbn);
    }
    public static int getTotalBooks(){
        return totalBooks;
    }
    public void borrowBook(){
        if (isBorrowed){
            System.out.println("The book "+ this.title +" is already borrowed. " +
                    "Can't be borrowed again until it is returned.");

        }else {
            System.out.println("Enjoy the "+ this.title +
                    " book and please return it as soon as you finished reading it.");
            this.isBorrowed = true;
        }
    }
    public void returnBook(){
        if (isBorrowed) {
            System.out.println("Hope you enjoyed the " + this.title + " book. Please leave a review.");
            isBorrowed = false;
        } else {
            System.out.println("The book " + this.title + " is already available.");
        }
    }

    public static void main(String[] args) {
        Book book1 = new Book("Rashmirathi", "Ramdhari Singh Dinkar","1");
        Book book2 = new Book("2");
        System.out.println(Book.getTotalBooks());
        book1.borrowBook();
        book2.borrowBook();
        book1.borrowBook();
        book2.returnBook();
        book2.returnBook();
    }
}
