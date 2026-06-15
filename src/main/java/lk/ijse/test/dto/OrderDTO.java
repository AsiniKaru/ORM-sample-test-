package lk.ijse.test.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lk.ijse.test.entity.Customer;
import lk.ijse.test.entity.ItemOrder;

import java.util.List;

public class OrderDTO {
    private Long orderId;
    private String orderDate;
    private double orderPrice;

    private Long customerId;
}
