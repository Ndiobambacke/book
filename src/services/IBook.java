package services;
import entities.Book;
import entities.Category;
import java.util.List;

public interface IBook extends IGeneric<Book> {
    int delete(int id);

    List<Book> getAllByAuthor(String author);
    List<Book> getAllByCategory(String category);
    List<Book> getAllByPublicationYear(int year);


}
