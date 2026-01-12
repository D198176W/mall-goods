package com.cx.mall.user.service.impl;

import com.cx.mall.user.mapper.impl.UserReceiveAddressMapperImpl;
import com.cx.mall.user.entity.UserReceiveAddress;

public class UserReceiveAddressBaseServiceImpl extends BaseServiceImpl<UserReceiveAddressMapperImpl, UserReceiveAddress>{

    public UserReceiveAddressBaseServiceImpl() {
        setBaseDao(new UserReceiveAddressMapperImpl());
    }
}
