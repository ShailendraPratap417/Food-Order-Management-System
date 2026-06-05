package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.Orders;
import jsp.springfoodorder.repository.OrdersRepository;

@Repository
public class OrdersDao {

    @Autowired
    private OrdersRepository repository;

    public Orders saveOrder(Orders order) {
        return repository.save(order);
    }

    public List<Orders> getAllOrders() {
        return repository.findAll();
    }

    public Optional<Orders> getOrderById(int id) {
        return repository.findById(id);
    }

    public void deleteOrder(int id) {
        repository.deleteById(id);
    }
}