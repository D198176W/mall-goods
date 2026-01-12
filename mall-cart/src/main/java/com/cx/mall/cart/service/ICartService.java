package com.cx.mall.cart.service;

import com.cx.mall.cart.entity.Cart;

import java.util.List;

public interface ICartService {
    /**
     * 加入购物车
     * @param cart
     */
    void add(Cart cart);
    /**
     * 购物车列表
     * @param userId
     * @return
     */
    List<Cart> list(String userId);
    /**
     * 删除购物车
     * @param id
     */
    void removeById(String id);
}
