package main;
import config.ConnectionDB;
import entities.Book;
import entities.Category;
import services.IBook;
import services.ICategory;
import services.impl.BookImpl;
import services.impl.CategoryImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ICategory dao = new CategoryImpl();
        Category c = new Category(); //dao.get(2);
        /*Scanner scan = new Scanner(System.in);
        System.out.println("veuillez choisir nom de categorie");
        c.setName(scan.nextLine());
        c.setState(false);
        dao.create(c);
        dao.delete(2);

        for (Category cat : dao.getAll()) {
            System.out.println(cat);
        }*/
        ICategory categoryDao = new CategoryImpl();

        IBook bookDao = new BookImpl();

        /*for (Category categorys : categoryDao.getAll()) {
            System.out.println(categorys);
        }*/
        for (Book book : bookDao.getAll()) {
            System.out.println(book);

        }
    }
}
