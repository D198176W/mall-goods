package com.cx.mall.goods.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cx.mall.goods.entity.SkuInfo;
import com.cx.mall.goods.mapper.SkuInfoMapper;
import com.cx.mall.goods.model.Stock;
import com.cx.mall.goods.service.ISkuInfoService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 商品表 服务实现类
 * </p>
 *
 * @author ke
 * @since 2025-04-21
 */
@Service
public class SkuInfoServiceImpl extends ServiceImpl<SkuInfoMapper, SkuInfo> implements ISkuInfoService {
    public IPage<SkuInfo> page(SkuInfo skuInfo, Page page) {
        // 条件构建器
        LambdaQueryChainWrapper<SkuInfo> queryChainWrapper = new
                LambdaQueryChainWrapper<>(baseMapper);
        // 按商品 ID 查询
        if(skuInfo.getId() != null){
            queryChainWrapper.eq(SkuInfo::getId,skuInfo.getId());
        }
        // 按商品类别查询
        if(skuInfo.getCategoryId() != null){
            queryChainWrapper.eq(SkuInfo::getCategoryId,skuInfo.getCategoryId());
        }
        // 按品牌查询
        if(skuInfo.getBrandId() != null){
            queryChainWrapper.eq(SkuInfo::getBrandId,skuInfo.getBrandId());
        }
// 按商品名称查询
        if(skuInfo.getSkuName() != null){
            queryChainWrapper.like(SkuInfo::getSkuName,skuInfo.getSkuName());
        }
        return queryChainWrapper.page(page);
    }

    public void dcount(List<Stock> stocks) throws Exception {
        /*
         * 遍历购物车数据
         * 如果找到库存商品，计算库存剩余量
         * 如果库存剩余量>=0，修改库存，否则抛出异常
         */
        for (Stock stock : stocks) {
            SkuInfo skuInfo = baseMapper.selectById(stock.getSkuId());
            if(skuInfo != null){
                int margin = skuInfo.getNum() - stock.getNum();
                if(margin >= 0){
                    // 条件构造器
                    LambdaUpdateChainWrapper<SkuInfo> updateChainWrapper = new
                            LambdaUpdateChainWrapper<>(baseMapper);
                    // 只修改 num 字段的值
                    updateChainWrapper.eq(SkuInfo::getId,skuInfo.getId())
                            .set(SkuInfo::getNum,margin).update();
                }else {
                    throw new Exception("库存不足");
                }
            }
        }
    }

}
