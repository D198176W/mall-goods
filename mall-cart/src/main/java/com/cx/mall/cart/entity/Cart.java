package com.cx.mall.cart.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Cart {

    private String _id; // 编号
    private String userId; // 用户 ID
    private String name; // 商品名称
    private Integer price; // 价格
    private String image; // 图片
    private String skuId; // 商品 ID
    private Integer num; // 数量
    private LocalDateTime createTime; // 创建时间
}
