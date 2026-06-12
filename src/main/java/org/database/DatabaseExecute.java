package org.database;

import java.sql.*;
import java.util.List;

public class DatabaseExecute {

    static String jdbcUrl = "jdbc:oracle:thin:@frp-off.com:36099/orcl";
    static String username = "manager";
    static String password = "m123";
    //static Connection conn=null;
    //static ResultSet rs=null;
    //static PreparedStatement pstmt=null;
    //static  Statement stmt=null;

    public static Connection getConnection() throws SQLException {//连接数据库
        Connection conn=null;
        try {
            // 从配置文件读取数据库配置
            // 显式加载驱动（兼容旧版本 JDK）
            Class.forName("oracle.jdbc.OracleDriver");
            conn = DriverManager.getConnection(jdbcUrl, username, password);

        } catch (ClassNotFoundException e) {
            System.err.println("Oracle JDBC 驱动未找到！");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("数据库连接失败！");
            e.printStackTrace();
        }
        return conn;
    }

    public static void closeConnection(Connection conn) {//关闭数据库
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("关闭数据库连接失败: " + e.getMessage());
        }
    }

    public static ResultSet executeQuerynox(String sql) throws SQLException{
        Connection conn=getConnection();
        Statement stmt= conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

        ResultSet rs=stmt.executeQuery(sql);

        return rs;
    }


    public static ResultSet executeQuery(String sql, Object... params) throws SQLException {
        Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql,ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

        for (int i = 0; i < params.length; i++) {
            pstmt.setObject(i + 1, params[i]);
        }

        return pstmt.executeQuery();
    }


    // 执行更新（INSERT/UPDATE/DELETE）
    public static int executeUpdate(String sql, Object... params) throws SQLException {
        Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql,ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

        for (int i = 0; i < params.length; i++) {
            pstmt.setObject(i + 1, params[i]);
        }

        return pstmt.executeUpdate();
    }

    public static int executeBatch(String sql, List<String>idlist) throws SQLException{
        Connection conn = getConnection();
        PreparedStatement pstmt = conn.prepareStatement(sql,ResultSet.TYPE_SCROLL_INSENSITIVE,
                ResultSet.CONCUR_READ_ONLY);

       for(int i=0;i<idlist.size();i++){
           pstmt.setString(1, idlist.get(i));
           pstmt.addBatch();
       }

        // 5. 执行批量操作
        int[] result = pstmt.executeBatch();

       return result.length;
    }

}
