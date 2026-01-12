package com.cx.mall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Hello world!
 *
 */
@SpringBootApplication
@MapperScan (basePackages = "com.cx.mall.dao")
public class MallApplication
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }
}

