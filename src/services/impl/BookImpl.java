package services.impl;

import services.IBook;
import config.ConnectionDB;
import entities.Book;
import entities.Category;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookImpl implements IBook {
        private ConnectionDB db = new ConnectionDB();
        private ResultSet rs;
        private int ok;

        @Override
        public int create(Book book) {
            String sql = "insert into book (title, author, isbn, count_pages, publication_year, category_id, created_at, updated_at) values (?,?,?,?,?,?,?,?)";
            try {
                db.initPrepar(sql);
                db.getPstm().setString(1, book.getTitle());
                db.getPstm().setString(2, book.getAuthor());
                db.getPstm().setString(3, book.getIsbn());
                db.getPstm().setInt(4, book.getCountPage(10));
                db.getPstm().setInt(5, book.getPublication_year(2000));
                if (book.getCategory() != null) {
                    db.getPstm().setInt(6, book.getCategory().getId());
                } else {
                    db.getPstm().setObject(6, null);
                }
                db.getPstm().setObject(7, LocalDateTime.now());
                db.getPstm().setObject(8, null);
                ok = db.executeMaj();

            } catch (Exception e) {
                e.printStackTrace();
            }
            return ok;
        }
    @Override
    public int update(Book book) {
        String sql = "update book set title=?, author=?, isbn=?, count_pages=?, publication_year=?, category_id=?, updated_at=? where id=?";
        try {
            db.initPrepar(sql);

            db.getPstm().setString(1, book.getTitle());
            db.getPstm().setString(2, book.getAuthor());
            db.getPstm().setString(3, book.getIsbn());
            db.getPstm().setInt(4, book.getCountPage(10));
            db.getPstm().setInt(5, book.getPublication_year(2000));
            if (book.getCategory() != null) {
                db.getPstm().setInt(6, book.getCategory().getId());
            } else {
                db.getPstm().setObject(6, null);
            }
            db.getPstm().setObject(7, LocalDateTime.now());
            db.getPstm().setInt(8, book.getId());
            ok = db.executeMaj();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return ok;
    }

    @Override
    public int delete(Book book) {
        return ok;
    }

    @Override
    public int delete(int id) {
        String sql = "delete from book where id=?";
        try {
            db.initPrepar(sql);

            db.getPstm().setInt(1, id);
            ok = db.executeMaj();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return ok;
    }

    @Override
    public List<Book> getAll() {
        String sql = "select b.*, c.id as c_id, c.created_at as c_created_at, c.updated_at as c_updated_at, c.name as c_name, c.state as c_state from book b left join category c on b.category_id = c.id order by b.title asc";
        List<Book> books = new ArrayList<Book>();

        try {
            db.initPrepar(sql);
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = null;
                int cid = rs.getInt("c_id");
                if (!rs.wasNull()) {
                    category = new Category(
                            rs.getInt("c_id"),
                            rs.getObject("c_created_at", LocalDateTime.class),
                            rs.getObject("c_updated_at", LocalDateTime.class),
                            rs.getString("c_name"),
                            rs.getBoolean("c_state")
                    );
                }

                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );

                books.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return books;
    }

    @Override
    public Book get(int id) {
        String sql = "select b.*, c.id as c_id, c.created_at as c_created_at, c.updated_at as c_updated_at, c.name as c_name, c.state as c_state from book b left join category c on b.category_id = c.id where b.id=?";
        Book book = null;
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, id);
            rs = db.executeSelect();
            if (rs.next()) {
                Category category = null;
                int cid = rs.getInt("c_id");
                if (!rs.wasNull()) {
                    category = new Category(
                            rs.getInt("c_id"),
                            rs.getObject("c_created_at", LocalDateTime.class),
                            rs.getObject("c_updated_at", LocalDateTime.class),
                            rs.getString("c_name"),
                            rs.getBoolean("c_state")
                    );
                }
                book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return book;
    }

    @Override
    public List<Book> getAllByAuthor(String author) {
        String sql = "select b.*, c.id as c_id, c.created_at as c_created_at, c.updated_at as c_updated_at, c.name as c_name, c.state as c_state from book b left join category c on b.category_id = c.id where b.author ilike ? order by b.title asc";
        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, "%" + author + "%");
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = null;
                int cid = rs.getInt("c_id");
                if (!rs.wasNull()) {
                    category = new Category(
                            rs.getInt("c_id"),
                            rs.getObject("c_created_at", LocalDateTime.class),
                            rs.getObject("c_updated_at", LocalDateTime.class),
                            rs.getString("c_name"),
                            rs.getBoolean("c_state")
                    );
                }
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
                books.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return books;
    }

    @Override
    public List<Book> getAllByCategory(String Category) {
        String sql = "select b.*, c.id as c_id, c.created_at as c_created_at, c.updated_at as c_updated_at, c.name as c_name, c.state as c_state from book b left join category c on b.category_id = c.id where c.name ilike ? order by b.title asc";
        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setString(1, "%" + Category + "%");
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = null;
                int cid = rs.getInt("c_id");
                if (!rs.wasNull()) {
                    category = new Category(
                            rs.getInt("c_id"),
                            rs.getObject("c_created_at", LocalDateTime.class),
                            rs.getObject("c_updated_at", LocalDateTime.class),
                            rs.getString("c_name"),
                            rs.getBoolean("c_state")
                    );
                }
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
                books.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return books;
    }

    @Override
    public List<Book> getAllByPublicationYear(int year) {
        String sql = "select b.*, c.id as c_id, c.created_at as c_created_at, c.updated_at as c_updated_at, c.name as c_name, c.state as c_state from book b left join category c on b.category_id = c.id where b.publication_year = ? order by b.title asc";
        List<Book> books = new ArrayList<Book>();
        try {
            db.initPrepar(sql);
            db.getPstm().setInt(1, year);
            rs = db.executeSelect();
            while (rs.next()) {
                Category category = null;
                int cid = rs.getInt("c_id");
                if (!rs.wasNull()) {
                    category = new Category(
                            rs.getInt("c_id"),
                            rs.getObject("c_created_at", LocalDateTime.class),
                            rs.getObject("c_updated_at", LocalDateTime.class),
                            rs.getString("c_name"),
                            rs.getBoolean("c_state")
                    );
                }
                Book book = new Book(
                        rs.getInt("id"),
                        rs.getObject("created_at", LocalDateTime.class),
                        rs.getObject("updated_at", LocalDateTime.class),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("isbn"),
                        rs.getInt("count_pages"),
                        rs.getInt("publication_year"),
                        category
                );
                books.add(book);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.closeConnection();
        }
        return books;
    }
}

