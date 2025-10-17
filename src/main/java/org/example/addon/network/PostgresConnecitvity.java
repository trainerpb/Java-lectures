package org.example.addon.network;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PostgresConnecitvity {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        // step 1 : load driver class (not needed in modern days)
        Class.forName("org.postgresql.Driver");

        // step -2: Obtain connection using url and credentials
       Connection connection= DriverManager.getConnection("jdbc:postgresql://192.168.137.84:5432/ragdb","soham","admin");

        System.out.println("Yahoo! I have connected to Postgres!");

        //Step -3: get a prepared statement
        String sql= """
                CREATE TABLE BATTER(
                NAME VARCHAR(50),
                TEAM VARCHAR(20),
                RUNS INTEGER)
                """;
        PreparedStatement ps=connection.prepareStatement(sql);
        // 4th step: execute the SQL

        ps.execute();
        ps.close();
        connection.close();






    }
}
