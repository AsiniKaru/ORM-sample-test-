package lk.ijse.test.service.impl;

import lk.ijse.test.dto.ItemDTO;
import lk.ijse.test.entity.Item;
import lk.ijse.test.repository.ItemRepository;
import lk.ijse.test.service.ItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class ItemServiceImpl implements ItemService {

    private ItemRepository itemRepository;

    public ItemServiceImpl(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @Override
    public void saveItem(ItemDTO itemDTO) {
        log.info("Saving item into DB");
        try {
            if (itemDTO.getItemName() == null) {
                throw new RuntimeException("item name is null");
            }

            Item item = new Item();
            item.setItemName(itemDTO.getItemName());
            item.setItemPrice(itemDTO.getItemPrice());
            itemRepository.save(item);
        } catch (Exception e) {
            log.error("Error saving item: {}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ItemDTO> getItems() {
        log.info("getItems");
        try {
            List<Item> items = itemRepository.findAll();
            List<ItemDTO> itemDTOS = new ArrayList<>();
            for (Item item : items) {
                ItemDTO itemDTO = new ItemDTO();
                itemDTO.setItemName(item.getItemName());
                itemDTO.setId(item.getId());
                itemDTO.setItemPrice(item.getItemPrice());
                itemDTOS.add(itemDTO);
            }
            return itemDTOS;
        } catch (Exception e) {
            log.error("Error fetching items: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void updateItem(ItemDTO itemDTO) {
        log.info("updateItem");
        try {
            if (itemDTO.getId() == null) {
                throw new RuntimeException("item id is null");
            }
            if (itemDTO.getItemName() == null) {
                throw new RuntimeException("item name is null");
            }
            if (itemDTO.getItemPrice() == 0) {
                throw new RuntimeException("item price is null");
            }
            Optional<Item> itemOptional = itemRepository.findById(itemDTO.getId());
            if (!itemOptional.isPresent()) {
                throw new RuntimeException("Item not found");
            }
            Item item = itemOptional.get();
            item.setItemName(itemDTO.getItemName());
            item.setItemPrice(itemDTO.getItemPrice());
            itemRepository.save(item);
        } catch (Exception e) {
            log.error("Error updating item: {}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ItemDTO> getItemsByName(String itemName) {
        log.info("getItemsByName");
        try {
            List<ItemDTO> itemDTOS = new ArrayList<>();
            List<Item> items = itemRepository.filterItems(itemName);
            for (Item item : items) {
                ItemDTO itemDTO = new ItemDTO();
                itemDTO.setItemName(item.getItemName());
                itemDTO.setId(item.getId());
                itemDTOS.add(itemDTO);
            }
            return itemDTOS;
        } catch (Exception e) {
            log.error("Error filtering items: {}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}
