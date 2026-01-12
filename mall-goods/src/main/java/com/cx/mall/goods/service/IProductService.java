package com.cx.mall.goods.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.cx.mall.goods.model.Product;

public interface IProductService {
    /**
     * 查询商品
     * @param product
     * @return
     */
    IPage page(Product product);
}
