package com.cx.mall.user.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

//public class UserInfo {
//}

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserInfo implements Serializable {

    private static final long serialVersionUID = 1L;
    private Long id; // 编号
//    private String ussername; // 用户名 他这里username多写了一个s
    private String username;
    private String password; // 密码
    private String email; // 邮箱
    private String nickName; // 昵称
    private String note; // 备注信息
    private LocalDateTime createTime; // 创建时间
    private Integer status; // 账号启用状态：1->禁用;0->启用
}