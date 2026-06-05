package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.OrderItem;

public interface OrderItemRepository  extends JpaRepository<OrderItem, Integer>{

}
