package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
	

}
