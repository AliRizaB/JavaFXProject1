package com.example.dims_project_1.controller;

import com.example.dims_project_1.dbConnection.OrderDBConnection;
import com.example.dims_project_1.models.Order;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderController {
    static final OrderDBConnection DB_CONNECT = new OrderDBConnection();

    @FXML
    private ChoiceBox<String> customerSelector;

    @FXML
    private ChoiceBox<String> productSelector;

    @FXML
    private ChoiceBox<String> statusSelector;

    @FXML
    private TextField orderCity;

    @FXML
    private DatePicker orderDate;


    // Adding Items to Selectors
    public void initialize() {
        loadStatus();
        loadCustomers();
        loadProduct();
        orderDate.setValue(LocalDate.now());
    }


    private void loadStatus() {
        List<String> orderStates = new ArrayList<>();
        orderStates.add("-- SELECT AN OPTION --");
        orderStates.add("Pending");
        orderStates.add("Processing");
        orderStates.add("Shipped");
        orderStates.add("Delivered");
        statusSelector.setItems(FXCollections.observableArrayList(orderStates));
        statusSelector.getSelectionModel().selectFirst();
    }

    private void loadCustomers() {
        customerSelector.setItems(FXCollections.observableArrayList(DB_CONNECT.getCustomers()));
        customerSelector.getItems().addFirst("-- SELECT AN OPTION --");
        customerSelector.getSelectionModel().selectFirst();
    }

    private void loadProduct() {
        productSelector.setItems(FXCollections.observableArrayList(DB_CONNECT.getProducts()));
        productSelector.getItems().addFirst("-- SELECT AN OPTION --");
        productSelector.getSelectionModel().selectFirst();
    }

    // BUTTONS
    @FXML
    void clearOrdersField(ActionEvent event) {
        statusSelector.getSelectionModel().selectFirst();
        customerSelector.getSelectionModel().selectFirst();
        productSelector.getSelectionModel().selectFirst();
        orderCity.clear();
        orderDate.setValue(LocalDate.now());
    }

    @FXML
    void closeButton(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void refreshContent(ActionEvent event) {
        initialize();
    }


    // CRUD OPERATIONS
    @FXML
    void ordersCreateAction(ActionEvent event) {
        boolean valuesCorrect = checkValues(orderCity.getText(),
                event);
        if (valuesCorrect) {

            Order order = new Order(
                    Integer.parseInt(customerSelector.getValue().split(" ")[0]),
                    Integer.parseInt(productSelector.getValue().split(" ")[0]),
                    orderDate.getValue(),
                    orderCity.getText(),
                    statusSelector.getValue()
            );
            int res = DB_CONNECT.createOrder(order);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Order with customerId: " + customerSelector.getValue().split(" ")[0] +
                        " and \nproductId: " + Integer.parseInt(productSelector.getValue().split(" ")[0]) + " saved");
                alert.showAndWait();
            } else if (res == -1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Order with customerId: " + customerSelector.getValue().split(" ")[0] +
                        " and \nproductId: " + Integer.parseInt(productSelector.getValue().split(" ")[0]) + " EXIST");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Creating Order!");
                alert.showAndWait();
            }

        }

    }

    @FXML
    void ordersDeleteAction(ActionEvent event) {
        boolean valuesCorrect = (checkState(customerSelector) && checkState(productSelector));
        if (valuesCorrect) {
            int customerId = Integer.parseInt(customerSelector.getValue().split(" ")[0]);
            int productId = Integer.parseInt(productSelector.getValue().split(" ")[0]);
            int result = DB_CONNECT.deleteOrder(customerId, productId);
            try {
                if (result > 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("SUCCESS");
                    alert.setHeaderText("Order with customerId: " + customerId
                            + " and productId: " + productId
                            + " Has Been DELETED");
                    alert.showAndWait();
                } else if (result == 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText("Order with customerId: " + customerId
                            + " and productId: " + productId
                            + " not found");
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
    void ordersReadAction(ActionEvent event) {
        boolean valuesCorrect = (checkState(customerSelector) && checkState(productSelector));
        if (valuesCorrect) {
            int customerId = Integer.parseInt(customerSelector.getValue().split(" ")[0]);
            int productId = Integer.parseInt(productSelector.getValue().split(" ")[0]);
            Optional<Order> order = DB_CONNECT.getOrderById(customerId, productId);
            if (order.isPresent()) {
                customerSelector.getSelectionModel().select(DB_CONNECT.findCustomer(order.get().getCustomerId()));
                productSelector.getSelectionModel().select(DB_CONNECT.findProduct(order.get().getProductId()));
                orderDate.setValue(order.get().getOrderDate());
                orderCity.setText(order.get().getCity());
                statusSelector.getSelectionModel().select(order.get().getStatus());
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Order with customerId: " + customerId
                        + " and productId: " + productId
                        + " not found");
                alert.showAndWait();
            }
        }
    }

    @FXML
    void ordersUpdateAction(ActionEvent event) {
        boolean valuesCorrect = (checkState(customerSelector) && checkState(productSelector));
        if (valuesCorrect) {
            Order order = new Order(
                    Integer.parseInt(customerSelector.getValue().split(" ")[0]),
                    Integer.parseInt(productSelector.getValue().split(" ")[0]),
                    orderDate.getValue(),
                    orderCity.getText(),
                    statusSelector.getValue()
            );
            int res = DB_CONNECT.updateOrder(order.getCustomerId(), order.getProductId(), order);
            if (res > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Order with customerId " + order.getCustomerId()
                        + "\nand productId: " + order.getProductId() + " updated");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("An Error While Updating order!");
                alert.showAndWait();
            }
        }
    }

    public boolean checkState(ChoiceBox<String> selector) {
        if (selector.getValue().equals("-- SELECT AN OPTION --")) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Please Select A Valid Option!");
            alert.showAndWait();
            return false;
        }
        return true;
    }

    private boolean checkValues(String city, ActionEvent event) {
        if (city.isEmpty() || city.length() > 20) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("City is not Suitable!");
            alert.showAndWait();
            return false;
        }
        if (!checkState(statusSelector) || !checkState(productSelector) || !checkState(customerSelector)) {
            return false;
        }
        return true;

    }

}
