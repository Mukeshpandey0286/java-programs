package OOPS_Conceept.Classes;

import java.util.ArrayList;
import java.util.List;

public class aggregation {
    public static void main(String[] args) {
       book b1 = new book("unknown");
       book b2 = new book("known");
       library l1 = new library();
       l1.addBook(b2);
       l1.addBook(b1);
       l1.showBook();
    }
}


class library {
    private List <book> books = new ArrayList<>();
public void addBook(book b){
    books.add(b);
}

public void showBook(){
    System.out.println("Books in library :- ");
    for(book b:books){
        System.out.println(b.setValue());
    }
}
    
}

class book{
private String BookName ;
    public book(String BookName){
        this.BookName = BookName;
    }

    public String setValue(){
        return BookName;
    }
}
