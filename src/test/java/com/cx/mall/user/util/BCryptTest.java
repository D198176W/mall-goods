package com.cx.mall.user.util;

import org.junit.Test;
import org.mindrot.jbcrypt.BCrypt;

public class BCryptTest {
    @Test
    public void encrypt(){
        // 生成密码
        String hashpw = BCrypt.hashpw("123456",BCrypt.gensalt());
        System.out.println(hashpw);
    }
    @Test
    public void verify(){
        String hashpw = "encrypt()方法生成的密码";
        // 验证密码
        boolean checkpw = BCrypt.checkpw("123456", hashpw);
        System.out.println(checkpw);
    }
}
