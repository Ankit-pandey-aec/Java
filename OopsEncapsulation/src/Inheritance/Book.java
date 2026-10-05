package Inheritance;

public class Book extends LibraryItem {
    private long isbn;
    private boolean isBorrowed;

    public Book(String title , String author , String itemId){
     isbn  = (long) (Math.random() * 1000);
     this.title = title;
     this.author =author;
     this.itemId = itemId;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public long getIsbn() {
        return isbn;
    }

    @Override
    public void checkOut() {
       if (isBorrowed){
           System.out.println("Book is not available");
       } else {
           System.out.println("Your book is borrowed");
           isBorrowed = true;
       }
    }

    @Override
    public void returnItem() {
        if (isBorrowed){
            System.out.println("Thank you for returning");
            isBorrowed = false;
        } else {
            System.out.println("Book is already available");
        }
    }
}
