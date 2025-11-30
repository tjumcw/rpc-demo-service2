package com.mcw.distributed.soa;

import com.mcw.distributed.dto.UserDTO;
import com.mcw.distributed.soa.dto.OrderDTO;

import java.util.HashMap;
import java.util.Map;

public class OrderServiceImpl implements OrderSoaService{

    private static final Map<Long, OrderDTO> orderMap = new HashMap<>();


    static {
        orderMap.put(1L, new OrderDTO(1L, "订单1"));
        orderMap.put(2L, new OrderDTO(2L, "订单2"));
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        return orderMap.get(id);
    }
}
