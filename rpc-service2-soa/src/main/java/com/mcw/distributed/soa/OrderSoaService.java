package com.mcw.distributed.soa;

import com.mcw.distributed.soa.dto.OrderDTO;

public interface OrderSoaService {

    OrderDTO getOrderById(Long id);
}
