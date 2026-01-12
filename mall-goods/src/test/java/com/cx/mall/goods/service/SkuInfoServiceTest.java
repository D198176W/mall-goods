package com.cx.mall.goods.service;
//import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryChainWrapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.cx.mall.goods.entity.SkuInfo;
import com.cx.mall.goods.mapper.SkuInfoMapper;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@SpringBootTest
@RunWith(SpringRunner.class)
public class SkuInfoServiceTest {
    @Autowired
    private ISkuInfoService skuInfoService;
    @Autowired
    private SkuInfoMapper skuInfoMapper;
    @Test
    public void page(){
        SkuInfo skuInfo = new SkuInfo();
        skuInfo.setCategoryId(61L);
        Page page = new Page(1,3);
        IPage<SkuInfo> result = skuInfoService.page(skuInfo, page);
        result.getRecords().stream().forEach(e->System.out.println(e.getSkuName()));
    }

    @Test
    public void save(){
        SkuInfo skuInfo = new SkuInfo();
        skuInfo.setId(System.currentTimeMillis());
        skuInfo.setSkuName("测试商品");
        skuInfo.setCategoryId(61L);
        skuInfo.setBrandId(1L);
        skuInfoService.save(skuInfo);
    }
    @Test
    public void deleteById(){
        // 删除
        skuInfoService.removeById(1);
        // 查询
        SkuInfo skuInfo = skuInfoService.getById(1);
    }

//    @Test
//    public void test1(){
//        LambdaQueryChainWrapper<SkuInfo> queryChainWrapper =
//                new LambdaQueryChainWrapper<>(skuInfoMapper);
//        List<SkuInfo> skuinfos = queryChainWrapper.list();
//                .like(SkuInfo::getSkuName,"128G")
//                .between(SkuInfo::getPrice,4000,5000)
//                .list();
//    }

}
