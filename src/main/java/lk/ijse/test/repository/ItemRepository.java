package lk.ijse.test.repository;

import lk.ijse.test.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ItemRepository  extends JpaRepository<Item,Long> {
    @Query(value = "SELECT * FROM item WHERE (?1 IS NULL OR item_name LIKE %?1%)",
            nativeQuery = true)
    List<Item> filterItems(String itemName);
}
