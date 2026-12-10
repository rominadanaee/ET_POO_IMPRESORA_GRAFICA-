package com.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionDB {
    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";
    //private static final String URL = "jdbc:oracle:thin:@localhost:1521:ORCL";
    private static final String USER = "usuario_desarrollador";
    private static final String PASS = "123456";

    public static Connection conexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void main(String[] args) {
        try (Connection c = conexion()){
            System.out.println("Conexion exitosa");
        }catch(SQLException e){
            System.out.println("error con la conexion" + e.getMessage());
        }
    }
}



    