package service;

import model.Order;
import util.FileDatabase;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private static final String FILE_NAME = "order.txt";

    public boolean placeOrder(Order order) {
        order.setOrderId(FileDatabase.getNextId(FILE_NAME));
        String[] record = {
                String.valueOf(order.getOrderId()),
                String.valueOf(order.getUserId()),
                String.valueOf(order.getProductId()),
                String.valueOf(order.getQuantity()),
                String.valueOf(order.getTotalPrice()),
                order.getOrderDate(),
                order.getStatus()
        };
        return FileDatabase.addRecord(FILE_NAME, record);
    }

    public List<Order> getOrdersByUserId(int userId) {
        List<Order> orders = new ArrayList<>();
        List<String[]> records = FileDatabase.readAll(FILE_NAME);
        for (String[] record : records) {
            if (Integer.parseInt(record[1]) == userId) {
                orders.add(mapToOrder(record));
            }
        }
        return orders;
    }

    private Order mapToOrder(String[] record) {
        Order order = new Order();
        order.setOrderId(Integer.parseInt(record[0]));
        order.setUserId(Integer.parseInt(record[1]));
        order.setProductId(Integer.parseInt(record[2]));
        order.setQuantity(Integer.parseInt(record[3]));
        order.setTotalPrice(Double.parseDouble(record[4]));
        order.setOrderDate(record[5]);
        order.setStatus(record[6]);
        return order;
    }
}
