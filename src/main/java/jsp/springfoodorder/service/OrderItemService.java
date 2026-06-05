package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.OrderItemDao;
import jsp.springfoodorder.entity.OrderItem;
import jsp.springfoodorder.exception.NoDataFoundException;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemDao dao;

    public OrderItem saveOrderItem(OrderItem item) {
        return dao.saveOrderItem(item);
    }

    public List<OrderItem> getAllOrderItems() {
        return dao.getAllOrderItems();
    }

    public OrderItem getOrderItemById(int id) {

        Optional<OrderItem> opt = dao.getOrderItemById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            throw new NoDataFoundException("OrderItem not found with id " + id);
        }
    }

    public void deleteOrderItem(int id) {
        dao.deleteOrderItem(id);
    }
}