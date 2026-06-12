package org.controller.Customer;

import org.database.DatabaseExecute;

import javax.swing.*;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.SQLException;

public class getCustomInfo {
    private String cname=null;
    private ImageIcon icon=null;
    private int toget=0;
    private int finished=0;
    private int transporting=0;
    private boolean flag=true;

    public String getCname(){
        return cname;
    }
    public ImageIcon getIcon(){
        return icon;
    }
    public int getToget(){
        return toget;
    }
    public int getFinished(){
        return finished;
    }
    public int getTransporting(){
        return transporting;
    }
    public boolean getflag(){
        return flag;
    }

    public getCustomInfo(String id){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql1="select name,photo from custominfo where id =?";
            Object[] params1={id};
            ResultSet rs=db.executeQuery(sql1,params1);
            if(rs.next()) {
                cname = rs.getString(1);
                Blob photoblob = rs.getBlob(2);
                if (photoblob == null) {
                    flag = false;
                } else {
                    try (InputStream is = photoblob.getBinaryStream()) {
                        // 方式1：转换为字节数组
                        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                        byte[] data = new byte[4096];
                        int bytesRead;
                        while ((bytesRead = is.read(data, 0, data.length)) != -1) {
                            buffer.write(data, 0, bytesRead);
                        }
                        byte[] photoData = buffer.toByteArray();
                        // 使用示例：显示图片到Swing界面
                        icon = new ImageIcon(photoData);

                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        photoblob.free();  // 确保释放资源
                    }
                }
            }
            String sql2="select COUNT(*) from goods_info_finish where UserId= ?";
            ResultSet rs1=db.executeQuery(sql2,params1);
            if(rs1.next()){
                finished=rs1.getInt(1);
            System.out.println(finished);}
            String sql3="select COUNT(*) from goods_info_send where ToPhone in (select phone  from login where id=? and Type =3)";
            ResultSet rs2=db.executeQuery(sql3,params1);
            if(rs2.next())
                transporting=rs2.getInt(1);
            String sql4="select COUNT(*) from goods_info_receive where ToPhone in (select phone from login where id =? and Type = 3)";
            ResultSet rs3=db.executeQuery(sql4,params1);
            if(rs3.next())
                toget=rs3.getInt(1);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
