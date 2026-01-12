package com.cx.mall.user.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

//public class UserLoginLog {
//}
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UserLogin implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private Long userId;
    private String ip;
    private LocalDateTime createTime;
}