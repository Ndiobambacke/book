//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConnectionDB {
    private Connection cnx;
    private PreparedStatement pstm;
    private ResultSet rs;
    private int ok;

    public ConnectionDB() {
    }

    private void connect() {
        try {
            Class.forName("org.postgresql.Driver");
            this.cnx = DriverManager.getConnection("jdbc:postgresql://localhost:5433/book_db", "postgres", "Passer@1");
        } catch (Exception e) {
            System.out.println("Erreur de connexion à la BD : " + e.getMessage());
        }

    }

    public void initPrepar(String sql) {
        try {
            this.connect();
            this.pstm = this.cnx.prepareStatement(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ResultSet executeSelect() {
        this.rs = null;

        try {
            this.rs = this.pstm.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return this.rs;
    }

    public int executeMaj() {
        try {
            this.ok = this.pstm.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return this.ok;
    }

    public void closeConnection() {
        try {
            if (this.cnx != null) {
                this.cnx.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public PreparedStatement getPstm() {
        return this.pstm;
    }
}
