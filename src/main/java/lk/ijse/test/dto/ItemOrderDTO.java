package lk.ijse.test.dto;

import lk.ijse.test.entity.Item;
import lk.ijse.test.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemOrderDTO {
    private Long id;
    private Long orderId;
    private String orderDate;
    private double orderPrice;

    private Order order;
    private Item item;

}
