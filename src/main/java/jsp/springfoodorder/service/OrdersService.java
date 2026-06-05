package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.OrdersDao;
import jsp.springfoodorder.entity.MenuItem;
import jsp.springfoodorder.entity.OrderItem;
import jsp.springfoodorder.entity.Orders;
import java.time.LocalDateTime;

@Service
public class OrdersService {

    @Autowired
    private OrdersDao dao;

    public Orders saveOrder(Orders order) {

        double totalAmount = 0;

        List<OrderItem> items = order.getOrderItems();

        for (OrderItem item : items) {

            // ✅ Quantity validation
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than 0");
            }

            MenuItem menuItem = item.getMenuItem();

            double subtotal =
                    item.getQuantity() * menuItem.getPrice();

            item.setSubtotal(subtotal);

            item.setOrder(order);

            totalAmount += subtotal;
        }

        order.setTotalAmount(totalAmount);
        order.setOrderTime(LocalDateTime.now());

        return dao.saveOrder(order);
    }

    public List<Orders> getAllOrders() {
        return dao.getAllOrders();
    }

    public Orders getOrderById(int id) {
        Optional<Orders> opt = dao.getOrderById(id);
        return opt.orElse(null);
    }

    public void deleteOrder(int id) {
        dao.deleteOrder(id);
    }
}