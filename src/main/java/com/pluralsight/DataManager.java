package com.pluralsight;

import java.sql.*;
import org.apache.commons.dbcp2.BasicDataSource;

public class DataManager {

    private static final String url = "jdbc:mysql://localhost:3306/sakila";

    private static final String username = "root";
    private static final String password = "yearup";

    public static Connection connection;

    public static void loadConnection() {

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl(url);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        try {
            connection = dataSource.getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void getAllActors() {

        String query = "SELECT * FROM actor";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query); ResultSet resultSet = preparedStatement.executeQuery();) {

            while (resultSet.next()) {
                System.out.println("Actor ID: " + resultSet.getInt("actor_id"));
                System.out.println("First Name: " + resultSet.getString("first_name"));
                System.out.println("Last Name: " + resultSet.getString("last_name"));
                System.out.println("------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public static void getActorByLastName() {

        String query = "SELECT * FROM actor WHERE last_name = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query); ResultSet resultSet = preparedStatement.executeQuery();) {

            while (resultSet.next()) {
                System.out.println("Actor ID: " + resultSet.getInt("actor_id"));
                System.out.println("First Name: " + resultSet.getString("first_name"));
                System.out.println("Last Name: " + resultSet.getString("last_name"));
                System.out.println("------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void getMoviesByActor() {

        String query =
                "SELECT f.film_id, f.title " +
                "FROM film f JOIN film_actor fa ON f.film_id = fa.film_id " +
                "JOIN actor a ON fa.actor_id = a.actor_id " +
                "WHERE a.last_name = 'Chase'";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query); ResultSet resultSet = preparedStatement.executeQuery();) {

            while (resultSet.next()) {
                System.out.println("Film name: " + resultSet.getString("title"));
                System.out.println("------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}



