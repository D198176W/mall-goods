package com.cx.mall.user.service;

//public interface IBaseService {
//}

import java.util.List;

public interface IBaseService <T>{
    /**
     * 保存数据
     * @param entity
     */
    void save(T entity) throws Exception;
    /**
     * 修改数据
     * @param entity
     */
    void update(T entity) throws Exception;
    /**
     * 删除数据
     * @param id
     */
    void removeById(Object id) throws Exception;
    /**
     * 按 Id 查询
     * @param id
     */
    T getById(Object id) throws Exception;
    /**
     * 按条件查询
     * @param params
     * @return
     */
    T getOne(Object... params) throws Exception;
    /**
     * 按条件查询
     * @param params
     * @return
     */
    List<T> list(Object... params) throws Exception;
}