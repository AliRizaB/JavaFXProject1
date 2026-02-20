package com.example.dims_project_1.dbConnection;
import com.example.dims_project_1.models.Customer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.SQLException;
import java.util.Optional;

public class CustomerDBConnect {
    static final String DB_URL = DatabaseConfig.get("DB_URL");
    static final String USER = DatabaseConfig.get("DB_USER");
    static final String PASS = DatabaseConfig.get("DB_PASS");

    public int createCustomer(Customer customer){
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String params = customer.getId() + ", '" + customer.getName() + "','" + customer.getAddress() + "','" + customer.getTelephone() + "'";

            // Checking if the customer exists
            if(getCustomerById(customer.getId()).isPresent()) {
                result = -1;
            } else {
                String query = "INSERT INTO customers (id, name, address, telephone) VALUES (" + params + ");";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public Optional<Customer> getCustomerById(int id) {
        Customer customer = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM customers WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                customer = new Customer();
                customer.setId(resultSet.getInt("id"));
                customer.setName(resultSet.getString("name"));
                customer.setAddress(resultSet.getString("address"));
                customer.setTelephone(resultSet.getString("telephone"));
            }
        } catch (SQLException throwable) {
            throwable.printStackTrace();
        }
        if (customer != null)
            return Optional.of(customer);
        else
            return Optional.empty();
    }

    public int deleteCustomer(int id){
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM customers WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }

    public int updateCustomer(int id, Customer customer){
        int result;
        String params = "";
        if(!customer.getName().isEmpty())
            params += "name = '" + customer.getName() + "', ";
        if(!customer.getAddress().isEmpty())
            params += "address = '" + customer.getAddress() + "', ";
        if(!customer.getTelephone().isEmpty())
            params += "telephone =  '" + customer.getTelephone() + "', ";
        params = params.substring(0,params.length()-2);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE customers SET "+ params + " WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return result;
    }
}


