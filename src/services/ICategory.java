package services;

import entities.Category;

public interface ICategory extends IGeneric<Category> {

    int delete(int id);
}
