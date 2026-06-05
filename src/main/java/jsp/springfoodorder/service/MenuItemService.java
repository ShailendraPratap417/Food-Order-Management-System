package jsp.springfoodorder.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jsp.springfoodorder.dao.MenuItemDao;
import jsp.springfoodorder.entity.MenuItem;
import jsp.springfoodorder.exception.NoDataFoundException;

@Service
public class MenuItemService {

    @Autowired
    private MenuItemDao dao;

    public MenuItem saveMenuItem(MenuItem item) {
        return dao.saveMenuItem(item);
    }

    public List<MenuItem> getAllMenuItems() {
        return dao.getAllMenuItems();
    }

    public MenuItem getMenuItemById(int id) {

        Optional<MenuItem> opt = dao.getMenuItemById(id);

        if (opt.isPresent()) {
            return opt.get();
        } else {
            throw new NoDataFoundException("MenuItem not found with id " + id);
        }
    }
    public void deleteMenuItem(int id) {
        dao.deleteMenuItem(id);
    }
}