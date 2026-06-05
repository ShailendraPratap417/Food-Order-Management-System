package jsp.springfoodorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.springfoodorder.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {

}
