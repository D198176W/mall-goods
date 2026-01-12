//package com.cx.mall.user.controller;
//
//import com.cx.mall.common.util.JwtUtils;
//import com.cx.mall.common.util.ResponseVO;
//import com.cx.mall.user.entity.UserInfo;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController // 控制器
//@RequestMapping("/login")
//public class UserLoginController {
//    @Autowired // 注入业务层
//    private ILoginService loginService;
//    @PostMapping
//    public ResponseVO<UserInfo> login(@RequestBody UserLogin
//                                              userLogin, HttpServletResponse response) throws Exception {
//        // 登录
//        UserInfo userInfo = loginService.login(userLogin.getUsername(),
//                userLogin.getPassword());
//        // 登录成功后创建 token，并保存用户信息
//        Map<String,Object> map = new HashMap<>();
//        map.put("userId",userInfo.getId());
//        String token = JwtUtils.generateToken(map);
//        // 将 token 写入响应头
//        response.setHeader("Authorization", token);
//        return ResponseVO.success(userInfo);
//    }
//}