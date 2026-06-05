package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.RestaurantDao;
import jsp.springfoodorder.entity.Restaurant;
import jsp.springfoodorder.exception.NoDataFoundException;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantDao dao;

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return dao.saveRestaurant(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return dao.getAllRestaurants();
    }

    public Restaurant getRestaurantById(int id) {

        Optional<Restaurant> opt = dao.getRestaurantById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            throw new NoDataFoundException("Restaurant not found with id " + id);
        }
    }
    

    public void deleteRestaurant(int id) {
        dao.deleteRestaurant(id);
    }
}