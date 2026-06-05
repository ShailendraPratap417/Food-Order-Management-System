package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.Restaurant;
import jsp.springfoodorder.repository.RestaurantRepository;

@Repository
public class RestaurantDao {

    @Autowired
    private RestaurantRepository repository;

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    public Optional<Restaurant> getRestaurantById(int id) {
        return repository.findById(id);
    }

    public void deleteRestaurant(int id) {
        repository.deleteById(id);
    }
}