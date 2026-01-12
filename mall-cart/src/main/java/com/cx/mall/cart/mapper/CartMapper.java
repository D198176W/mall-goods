package com.cx.mall.cart.mapper;

import com.cx.mall.cart.entity.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CartMapper extends MongoRepository<Cart,String> {
}
