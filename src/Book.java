public class Book {
    String title;
    int pages;

    public Book(String title, int pages) {
        this.title = title;
        this.pages = pages;
    }

    String display() {
        return this.title + " (" + this.pages +" pages)";
    }

//    @Override
//    public String toString(){
//        return this.title + " (" + this.pages +" pages)";
//    }
}
