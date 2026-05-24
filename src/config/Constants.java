package config;

public class Constants {
    public static final String USER     = "postgres";
    public static final String PASSWORD = "Passer@1";  // use env var ideally
    public static final String DATABASE = "book_db";
    public static final int    PORT     = 5433;
    public static final String URL      = "jdbc:postgresql://localhost:" + PORT + "/" + DATABASE;
    public static final String DRIVER   = "org.postgresql.Driver";
}
