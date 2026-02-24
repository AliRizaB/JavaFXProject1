package com.example.dims_project_1.controller;

import com.example.dims_project_1.dbConnection.ProductDBConnect;
import com.example.dims_project_1.models.Product;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.util.Optional;

public class ProductController {
    static final ProductDBConnect DB_CONNECT = new ProductDBConnect();
    @FXML
    private TextField productSupplier;

    @FXML
    private TextField productId;

    @FXML
    private TextField productName;

    @FXML
    private TextField productPrice;

    @FXML
    void clearProductsField(ActionEvent event) {
        this.productId.clear();
        this.productName.clear();
        this.productSupplier.clear();
        this.productPrice.clear();
    }

    @FXML
    void closeButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void productsCreateAction(ActionEvent event) {

        boolean valuesCorrect = checkValues(
                productName.getText(),
                productSupplier.getText(),
                productPrice.getText(), event);

        if (valuesCorrect && checkId(productId.getText(), event) ) {
            Product product = new Product(Integer.parseInt(productId.getText()), productName.getText(), productSupplier.getText(), Float.parseFloat(productPrice.getText()));
            int res = DB_CONNECT.createProduct(product);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Product with id " + productId.getText() + " saved");
                alert.showAndWait();
            } else if (res == -1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("The Product Exist With Id: " + productId.getText());
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Creating Product!");
                alert.showAndWait();
            }
        }
    }

    @FXML
    void productsDeleteAction(ActionEvent event) {
        if (checkId(productId.getText(), event)) {
            int id = Integer.parseInt(productId.getText());
            int result = DB_CONNECT.deleteProduct(id);
            try {
                if (result > 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("SUCCESS");
                    alert.setHeaderText("Product with id: " + id + " Has Been DELETED");
                    alert.showAndWait();
                } else if (result == 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Product with id: " + id + " not found");
                    alert.showAndWait();
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("An Error Occurred");
                    alert.showAndWait();
                }
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Execution failed: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    void productsReadAction(ActionEvent event) {
        if (checkId(productId.getText(), event)) {
            int id = Integer.parseInt(productId.getText());
            Optional<Product> product = DB_CONNECT.getProductById(id);
            if (product.isPresent()) {
                productId.setText(Integer.toString(product.get().getId()));
                productName.setText(product.get().getName());
                productSupplier.setText(product.get().getSupplier());
                productPrice.setText(Float.toString(product.get().getPrice()));
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Product with id: " + id + " not found");
                alert.showAndWait();
            }
        }
    }

    @FXML
    void productsUpdateAction(ActionEvent event) {

        if (checkId(productId.getText(), event)) {

            Product product = new Product(
                    Integer.parseInt(productId.getText()),
                    productName.getText(),
                    productSupplier.getText(),
                    Float.parseFloat(productPrice.getText().isEmpty() ? "0" : productPrice.getText())
            );

            int res = DB_CONNECT.updateProduct(product.getId(), product);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Product with id " + productId.getText() + " updated");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Updating Product!");
                alert.showAndWait();
            }
        }
    }


    // Checking The id
    public boolean checkId(String id, ActionEvent event) {
        if (id.isEmpty() || checkIfNotDigit(id) || Integer.parseInt(id) <= 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Id is wrong!");
            alert.showAndWait();
            clearProductsField(event);
            return false;
        }
        return true;
    }

    public boolean checkIfNotDigit(String id) {
        for (int i = 0; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                if (id.charAt(i) == '.') {
                    break;
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkValues(String name, String supplier, String price, ActionEvent event) {
        if (name.isEmpty() || name.length() > 20) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Name is wrong!");
            alert.showAndWait();
            clearProductsField(event);
            return false;
        }
        if (supplier.isEmpty() || supplier.length() > 20) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Supplier is wrong!");
            alert.showAndWait();
            clearProductsField(event);
            return false;
        }
        if (checkIfNotDigit(price) || Float.parseFloat(price) < 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Price is wrong!");
            alert.showAndWait();
            clearProductsField(event);
            return false;
        }
        return true;

    }
}
