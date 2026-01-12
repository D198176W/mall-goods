package com.cx.mall.goods.service;

import com.cx.mall.goods.model.CategoryDTO;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@SpringBootTest
@RunWith(SpringRunner.class)
public class CategoryServiceTest {
    @Autowired
    private ICategoryService categoryService;
    @Test
    public void test1(){
       List<CategoryDTO> list = categoryService.listAll();
    }
}
