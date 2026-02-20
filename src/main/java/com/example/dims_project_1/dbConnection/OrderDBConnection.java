package com.example.dims_project_1.dbConnection;

import com.example.dims_project_1.models.Order;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import java.util.Optional;


public class OrderDBConnection {
    static final String DB_URL = DatabaseConfig.get("DB_URL");
    static final String USER = DatabaseConfig.get("DB_USER");
    static final String PASS = DatabaseConfig.get("DB_PASS");

    // Getting the List of customer and product from database
    public List<String> getCustomers(){
        List<String> customers = new ArrayList<>();
        String selection;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();

                String query = "SELECT id, name FROM customers";
                ResultSet resultSet = statement.executeQuery(query);

                while (resultSet.next()) {
                    selection = resultSet.getInt("id") + " -- " + resultSet.getString("name");

                    customers.add(selection);
                }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return customers;
    }

    public String findCustomer(int customerId){
        String selectedCustomer = "NOT FOUND";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();

            String query = "SELECT id,name FROM customers WHERE id =" + customerId;
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                selectedCustomer = resultSet.getInt("id") + " -- " + resultSet.getString("name");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return selectedCustomer;
    }

    public List<String> getProducts(){
        List<String> products = new ArrayList<>();
        String selection;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();

            String query = "SELECT id,name,price FROM products";
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                selection = resultSet.getInt("id") +
                        " -- " + resultSet.getString("name") +
                        " -- " + resultSet.getFloat("price");

                products.add(selection);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    public String findProduct(int productId){
        String selectedProduct = "NOT FOUND";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();

            String query = "SELECT id,name,price FROM products WHERE id =" + productId;
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                selectedProduct = resultSet.getInt("id") +
                        " -- " + resultSet.getString("name") +
                        " -- " + resultSet.getFloat("price");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return selectedProduct;
    }

    // CRUD OPERATIONS
    public int createOrder(Order order){
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String params = order.getCustomerId() +
                    "," + order.getProductId() +
                    ",'" + order.getOrderDate() +
                    "','" + order.getCity() +
                    "','" + order.getStatus() + "'";


            // Checking if the order exists
            if(getOrderById(order.getCustomerId(), order.getProductId()).isPresent()) {
                result = -1;
            } else {

                String query = "INSERT INTO orders (customerId, productId, orderDate, city, status) VALUES (" + params + ");";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public Optional<Order> getOrderById(int customerId, int productId) {
        Order order = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM orders WHERE customerId = " + customerId +
                    " AND " + "productId = " + productId ;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                order = new Order();
                order.setCustomerId(resultSet.getInt("customerId"));
                order.setProductId(resultSet.getInt("productId"));
                order.setOrderDate(resultSet.getObject("orderDate", LocalDate.class));
                order.setCity(resultSet.getString("city"));
                order.setStatus(resultSet.getString("status"));
            }
        } catch (SQLException throwable) {
            throwable.printStackTrace();
        }
        if (order != null)
            return Optional.of(order);
        else
            return Optional.empty();
    }

    public int deleteOrder(int customerId, int productId){
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM orders WHERE customerId = " + customerId + " AND "
                    + "productId = " + productId;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }

    public int updateOrder(int customerId, int productId, Order order){
        int result;
        String params = "";
        if(!order.getCity().isEmpty())
            params += "city = '" + order.getCity() + "', ";
        params += "orderDate = '" + order.getOrderDate() + "', ";
        params += "status =  '" + order.getStatus() + "'";
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE orders SET "+ params
                    + " WHERE customerId = " + customerId
                    + " AND productId = " + productId;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }
}
