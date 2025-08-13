package org.bdeb.a10.projet.utils;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://mysql-bdeb.alwaysdata.net/bdeb_projet_a10";
    private static final String USER = "bdeb_user1";
    private static final String PASSWORD = "Projet_final";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
