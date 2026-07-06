package com.ra.config;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final Properties PROPS = new Properties();

    static {

        try {
            InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
            if(in == null) {
                throw new RuntimeException("không thấy db.properties");
            }
            PROPS.load(in);
            Class.forName("org.postgresql.Driver");
        } catch (IOException e) {
            throw new RuntimeException(e);}
        catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public static Connection getConnection() {
        System.out.println(PROPS);
        try {

            Connection conn = DriverManager.getConnection(PROPS.getProperty("db.url"), PROPS.getProperty("db.username"), PROPS.getProperty("db.password"));
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    static void main() {
        System.out.println(PROPS);
    }

    public static void closeConnection(Connection conn) {
    }
}
