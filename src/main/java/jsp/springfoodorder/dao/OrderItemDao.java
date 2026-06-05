package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.OrderItem;
import jsp.springfoodorder.repository.OrderItemRepository;

@Repository
public class OrderItemDao {

    @Autowired
    private OrderItemRepository repository;

    public OrderItem saveOrderItem(OrderItem item) {
        return repository.save(item);
    }

    public List<OrderItem> getAllOrderItems() {
        return repository.findAll();
    }

    public Optional<OrderItem> getOrderItemById(int id) {
        return repository.findById(id);
    }

    public void deleteOrderItem(int id) {
        repository.deleteById(id);
    }
}