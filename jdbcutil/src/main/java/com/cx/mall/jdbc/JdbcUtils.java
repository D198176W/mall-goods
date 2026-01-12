package com.cx.mall.jdbc;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.apache.commons.beanutils.BeanUtils;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class JdbcUtils {
    private static DataSource dataSource;
//    private static final Object DruidDataSourceFactory = ;

    //静态代码块，静态代码块在类文件加载阶段,并且有且只执行一次，用于程序初始化，预处理操作
    static {
        //1.获取 properties 文件
        // 1.1 定义配置文件
        Properties properties = new Properties();
        // 1.2 加载配置文件
        InputStream inputStream =
                JdbcUtils.class.getClassLoader().getResourceAsStream("jdbc.properties");
        try {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //2.获取获取连接池对象
        try {
            // 获取连接池对象
            dataSource = DruidDataSourceFactory.createDataSource(properties);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    /**
     * 获取连接
     * @return
     */
    private static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
    /**
     * 释放资源
     * @throws SQLException
     */
    private static void close(Connection conn) throws SQLException {
        if(conn != null) conn.close();
    }
    private static void close(Connection conn, PreparedStatement ps) throws SQLException {
        if(ps != null) ps.close();
        if(conn != null) conn.close();
    }
    private static void close(Connection conn, PreparedStatement ps, ResultSet rs) throws
            SQLException {
        if(rs != null) rs.close();
        if(ps != null) ps.close();
        if(conn != null) conn.close();
    }
    /**
     * 更新操作
     * @param sql
     * @param params
     */
    public static void update(String sql,Object... params) throws SQLException {
        // 1. 获取连接
        Connection conn = getConnection();
        // 2. 获取执行 sql 的对象 Statement
        PreparedStatement ps = conn.prepareStatement(sql);
        // 3. 参数赋值
        for(int i = 0; i < params.length; i++){
            ps.setObject((i + 1),params[i]);
        }
        // 4. 执行 sql
        ps.executeUpdate();
        // 5. 释放资源
        close(conn,ps);
    }
    /**
     * 返回对象集合
     * @param sql
     * @param clazz 实体类
     * @param params
     * @return
     * @param <T>
     * @throws Exception
     */
    public static <T> List<T> queryList(String sql, Class<T> clazz, Object... params) throws
            Exception {
        // 1. 获取连接
        Connection conn = getConnection();
        // 2. 获取执行 sql 的对象 Statement
        PreparedStatement ps = conn.prepareStatement(sql);
        // 3. 参数赋值
        for(int i = 0; i < params.length; i++){
            ps.setObject((i + 1),params[i]);
        }
        // 4. 执行 sql
        ResultSet rs = ps.executeQuery();
        // 5.处理结果
        // 5.1 获取结果集元数据对象
        ResultSetMetaData metaData = rs.getMetaData();
        // 5.2 获取数据
        List<T> list = new ArrayList<>();
        while (rs.next()) {
            // 实例化具体数据类型对象
            T t = clazz.getConstructor().newInstance();
            // 字段个数,CamelCast()是自己编写的驼峰转换函数
            int columnCount = metaData.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
 /*
 * org.apache.commons.beanutils.BeanUtils;
 * BeanUtils.setProperty(bean, name, value)方法接受三个参数：
 * bean：将要设置属性的对象。
 * name：将要设置的属性名（通常是将属性名转换为对应的 setter 方法名，即将属性
名的首字母小写）。
 * value：要设置的值。
 */
                BeanUtils.setProperty(t,CamelCast(metaData.getColumnName(i)),rs.getObject(i));
                list.add(t);
            }
        }
        // 6. 释放资源
        close(conn,ps,rs);
        return list;
    }
    /**
     * 返回对象
     * @param sql
     * @param clazz
     * @param params
     * @return
     * @param <T>
     * @throws Exception
     */
    public static <T> T queryBean(String sql, Class<T> clazz, Object... params) throws Exception
    {
        // 1. 获取连接
        Connection conn = getConnection();
        // 2. 获取执行 sql 的对象 Statement
        PreparedStatement ps = conn.prepareStatement(sql);
        // 3. 参数赋值
        for(int i = 0; i < params.length; i++){
            ps.setObject((i + 1),params[i]);
        }
        // 4. 执行 sql
        ResultSet rs = ps.executeQuery();
        // 5.处理结果
        // 5.1 获取结果集元数据对象
        ResultSetMetaData metaData = rs.getMetaData();
        // 5.2 获取数据
        T t = null;
        while (rs.next()) {
            // 实例化具体数据类型对象
            t = clazz.getConstructor().newInstance();
            // 字段个数,CamelCast()是自己编写的驼峰转换函数
            int columnCount = metaData.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                BeanUtils.setProperty(t,CamelCast(metaData.getColumnName(i)),rs.getObject(i));
            }
        }
        // 6. 释放资源
        close(conn,ps,rs);
        return t;
    }
    /**
     * 下划线驼峰转换
     * @param str
     * @return
     */
    private static String CamelCast(String str){
        String[] parts = str.split("_");
        StringBuilder hump = new StringBuilder(parts[0]);
        for(int i = 1; i < parts.length; i++){
            // 首字母转换成大写
            String capitalizedString = Character.toString(parts[i].charAt(0)).toUpperCase() +
                    parts[i].substring(1);
            hump.append(capitalizedString);
        }
        return hump.toString();
    }
}
