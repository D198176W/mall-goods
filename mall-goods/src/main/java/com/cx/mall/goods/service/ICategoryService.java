package com.cx.mall.goods.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cx.mall.goods.entity.Category;
import com.cx.mall.goods.model.CategoryDTO;

import java.util.List;

/**
 * <p>
 * 商品类目 服务类
 * </p>
 *
 * @author ke
 * @since 2025-04-21
 */
public interface ICategoryService extends IService<Category> {

    /**
     * 查询多级分类
     * @return
     */
    List<CategoryDTO> listAll();
}
