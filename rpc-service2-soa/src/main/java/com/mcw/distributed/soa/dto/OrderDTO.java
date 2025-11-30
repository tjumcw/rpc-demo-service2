package com.mcw.distributed.soa.dto;

import java.io.Serial;
import java.io.Serializable;

public class OrderDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = -7450560621759548537L;


    private Long OrderId;

    private String OrderName;

    public OrderDTO(Long orderId, String orderName) {
        OrderId = orderId;
        OrderName = orderName;
    }

    public Long getOrderId() {
        return OrderId;
    }

    public void setOrderId(Long orderId) {
        OrderId = orderId;
    }

    public String getOrderName() {
        return OrderName;
    }

    public void setOrderName(String orderName) {
        OrderName = orderName;
    }

    @Override
    public String toString() {
        return "OrderDTO{" +
                "OrderId=" + OrderId +
                ", OrderName='" + OrderName + '\'' +
                '}';
    }
}
