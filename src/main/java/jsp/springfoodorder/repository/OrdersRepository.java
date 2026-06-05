package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.Orders;

public interface OrdersRepository  extends JpaRepository<Orders, Integer>{

}
