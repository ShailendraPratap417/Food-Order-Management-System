package jsp.springfoodorder.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.springfoodorder.entity.MenuItem;
import jsp.springfoodorder.repository.MenuItemRepository;

@Repository
public class MenuItemDao {

    @Autowired
    private MenuItemRepository repository;

    public MenuItem saveMenuItem(MenuItem item) {
        return repository.save(item);
    }

    public List<MenuItem> getAllMenuItems() {
        return repository.findAll();
    }

    public Optional<MenuItem> getMenuItemById(int id) {
        return repository.findById(id);
    }

    public void deleteMenuItem(int id) {
        repository.deleteById(id);
    }
}