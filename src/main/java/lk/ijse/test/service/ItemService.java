package lk.ijse.test.service;

import lk.ijse.test.dto.ItemDTO;

import java.util.List;

public interface ItemService {
    void saveItem(ItemDTO itemDTO);
    List<ItemDTO> getItems();
    void updateItem(ItemDTO itemDTO);
    List<ItemDTO> getItemsByName(String itemName);
}
