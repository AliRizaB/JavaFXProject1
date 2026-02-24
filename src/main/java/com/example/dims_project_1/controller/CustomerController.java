package com.example.dims_project_1.controller;

import com.example.dims_project_1.dbConnection.CustomerDBConnect;
import com.example.dims_project_1.models.Customer;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

import java.util.Optional;

public class CustomerController {

    static final CustomerDBConnect DB_CONNECT = new CustomerDBConnect();

    @FXML
    private TextField customerAddress;


    @FXML
    private TextField customerId;

    @FXML
    private TextField customerName;

    @FXML
    private TextField customerTel;

    @FXML
    void clearCustomerField(ActionEvent event) {
        this.customerId.clear();
        this.customerName.clear();
        this.customerAddress.clear();
        this.customerTel.clear();

    }

    @FXML
    void closeButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void customerCreateAction(ActionEvent event) {
        boolean valuesCorrect = checkValues(customerName.getText(),
                customerAddress.getText(),
                customerTel.getText(),
                event);
        if( valuesCorrect && checkId(customerId.getText(), event) ) {
            Customer customer = new Customer(
                    Integer.parseInt(customerId.getText()),
                    customerName.getText(),
                    customerAddress.getText(),
                    customerTel.getText()
            );
            int res = DB_CONNECT.createCustomer(customer);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Customer with id " + customerId.getText() + " saved");
                alert.showAndWait();
            } else if (res == -1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("The Customer Exist With Id: " + customerId.getText());
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Creating Customer!");
                alert.showAndWait();
            }
        }
    }



    @FXML
    void customerDeleteAction(ActionEvent event) {
        if(checkId(customerId.getText(), event)) {
            int id = Integer.parseInt(customerId.getText());
            int result = DB_CONNECT.deleteCustomer(id);
            try {
                if (result > 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("SUCCESS");
                    alert.setHeaderText("Customer with id: " + id + " Has Been DELETED");
                    alert.showAndWait();
                } else if (result == 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Customer with id: " + id + " not found");
                    alert.showAndWait();
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("An Error: Occurred");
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
    void customerReadAction(ActionEvent event) {
        if(checkId(customerId.getText(), event)) {
            int id = Integer.parseInt(customerId.getText());
            Optional<Customer> customer = DB_CONNECT.getCustomerById(id);
            if (customer.isPresent()) {
                customerId.setText(Integer.toString(customer.get().getId()));
                customerName.setText(customer.get().getName());
                customerAddress.setText(customer.get().getAddress());
                customerTel.setText(customer.get().getTelephone());
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Customer with id: " + id + " not found");
                alert.showAndWait();
            }
        }
    }

    @FXML
    void customerUpdateAction(ActionEvent event) {
        if(checkId(customerId.getText(), event)) {
            Customer customer = new Customer(
                    Integer.parseInt(customerId.getText()),
                    customerName.getText(),
                    customerAddress.getText(),
                    customerTel.getText()
            );
            int res = DB_CONNECT.updateCustomer(customer.getId(), customer);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Customer with id " + customerId.getText() + " updated");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Updating Customer!");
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
            clearCustomerField(event);
            return false;
        }
        return true;
    }

    public boolean checkIfNotDigit(String id) {
        for (int i = 0; i < id.length(); i++) {
            if (!Character.isDigit(id.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private boolean checkValues(String name, String address, String telephone, ActionEvent event) {
        if (name.isEmpty() || name.length() > 20) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Name is wrong!");
            alert.showAndWait();
            clearCustomerField(event);
            return false;
        }
        if (address.isEmpty() || address.length() > 40) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Address is wrong!");
            alert.showAndWait();
            clearCustomerField(event);
            return false;
        }
        if (telephone.isEmpty() || telephone.length() > 20) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Telephone is wrong!");
            alert.showAndWait();
            clearCustomerField(event);
            return false;
        }
        return true;

    }
}
