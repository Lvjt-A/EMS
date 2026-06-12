package org.controller.Customer;

import org.database.DatabaseExecute;

import javax.xml.crypto.Data;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class CustomQueryOrder {
    public ResultSet getRs(String text){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_all where id like ?";
            String id1="%"+text+"%";
            Object[] params={id1};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet gets1(String text,String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_receive where id like ? and ToPhone =?";
            String id1="%"+text+"%";
            Object[] params={id1,phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet gets2(String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_receive where ToPhone =?";
            Object[] params={phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet gettransporting(String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_send where ToPhone =?";
            Object[] params={phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    public ResultSet getstransporting1(String text,String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_send where id like ? and ToPhone =?";
            String id1="%"+text+"%";
            Object[] params={id1,phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet getfinished(String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_finish where ToPhone =?";
            Object[] params={phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
    public ResultSet getfinished1(String text,String phone){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from goods_info_finish where id like ? and ToPhone =?";
            String id1="%"+text+"%";
            Object[] params={id1,phone};
            ResultSet rs=db.executeQuery(sql,params);
            if(rs.next()) {
                System.out.println(rs.getString(1));
                rs.beforeFirst();
                return rs;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public List<String[]> getId(String text){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from login where id= ?";
            String id1="%"+text+"%";
            Object[] params={id1};
            List<String[]> data=new ArrayList<>();
            ResultSet rs=db.executeQuery(sql,params);
            while(rs.next()){
                if(rs.getInt(3)==2)
                {
                    String sql2="select name from stationinfo where id=?";
                    Object[] params1={rs.getString(1)};
                    ResultSet rs1=db.executeQuery(sql2,params1);
                    if(rs1.next()){
                        String[] row=new String[] {rs.getString(1),rs1.getString(1),"快递站"};
                        data.add(row);
                    }
                }
                else if(rs.getInt(3)==3){
                    String sql2="select name from custominfo where id=?";
                    Object[] params1={rs.getString(1)};
                    ResultSet rs1=db.executeQuery(sql2,params1);
                    if(rs1.next()){
                        String[] row=new String[] {rs.getString(1),rs1.getString(1),"快递站"};
                        data.add(row);
                    }
                }
            }
            return data;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
