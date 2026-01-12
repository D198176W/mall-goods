package com.cx.mall.goods.model;

import com.cx.mall.goods.entity.Category;
import lombok.Data;

import java.util.List;

@Data
public class CategoryDTO extends Category {
   // private static final long serialVersionUID = 1L;
    private List<CategoryDTO> categoryList;// 每个分类包含多个子分类
}
