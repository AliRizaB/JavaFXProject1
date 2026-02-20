package com.example.dims_project_1.dbConnection;

import com.example.dims_project_1.models.Product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
import java.sql.SQLException;
import java.util.Optional;

public class ProductDBConnect {
    static final String DB_URL = DatabaseConfig.get("DB_URL");
    static final String USER = DatabaseConfig.get("DB_USER");
    static final String PASS = DatabaseConfig.get("DB_PASS");

    public int createProduct(Product product) {
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String params = product.getId() + ", '" + product.getName() + "','" + product.getSupplier() + "','" + product.getPrice() + "'";

            // Checking if the Product exists
            if (getProductById(product.getId()).isPresent()) {
                result = -1;
            } else {
                String query = "INSERT INTO products (id, name, supplier, price) VALUES (" + params + ");";
                result = statement.executeUpdate(query);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public Optional<Product> getProductById(int id) {
        Product product = null;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM products WHERE id = " + id;
            ResultSet resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setSupplier(resultSet.getString("supplier"));
                product.setPrice(resultSet.getFloat("price"));
            }
        } catch (SQLException throwable) {
            throwable.printStackTrace();
        }
        if (product != null)
            return Optional.of(product);
        else
            return Optional.empty();
    }

    public int deleteProduct(int id) {
        int result;
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "DELETE FROM products WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public int updateProduct(int id, Product product) {
        int result;
        String params = "";
        if (!product.getName().isEmpty())
            params += "name = '" + product.getName() + "', ";
        if (!product.getSupplier().isEmpty())
            params += "supplier = '" + product.getSupplier() + "', ";
        if (product.getPrice() != 0)
            params += "price =  '" + product.getPrice() + "', ";
        params = params.substring(0, params.length() - 2);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASS)) {
            Statement statement = connection.createStatement();
            String query = "UPDATE products SET " + params + " WHERE id = " + id;
            result = statement.executeUpdate(query);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return result;
    }
}


