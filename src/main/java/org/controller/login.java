package org.controller;
import org.database.DatabaseExecute;
import org.entity.UserLoginInfo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class login {
    private String id = "error";
    private String phone = "error";
    private String password = "error";
    private int type=0;
    Connection conn=null;
    private String name=null;

    private String address=null;

    public String getUserId() {
        return id;
    }
    public void setUserNo(String id) {
        this.id = id;
    }
    public String getphone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getUserPwd() {
        return password;
    }

    public void setUserPwd(String password) {
        this.password = password;
    }

    public void setType(int type){
        this.type=type;
    }

    public void setName(String pname){ this.name=pname;}
    public String getName(){ return name;}
    public String getAddress(){
        return address;
    }
    public String getpId(){
        return id;
    }


    public Boolean selectPatient() throws SQLException {
        String sql="select id,Password from login where Phone=? and Type=?";
        System.out.println(phone);
        System.out.println(type);
        System.out.println(password);
        Object[] params={phone,type};
        try {
            DatabaseExecute db = new DatabaseExecute();
            ResultSet rs = db.executeQuery(sql, params);
            if(rs.next()){
                System.out.println(rs.getString(2));
                if(password.equals(rs.getString(2))) {
                    System.out.println(rs.getString(2));
                    id=rs.getString(1);
                    return true;
                }
                else
                    return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public Boolean selectAdmin() {
        String sql="select id,Password from login where Phone=? and Type=?";
        System.out.println(phone);
        System.out.println(type);
        System.out.println(password);
        Object[] params={phone,type};
        try {
            DatabaseExecute db = new DatabaseExecute();
            ResultSet rs = db.executeQuery(sql, params);
            if(rs.next()){
                System.out.println(rs.getString(2));
                if(password.equals(rs.getString(2))) {
                    System.out.println(rs.getString(2));
                    id=rs.getString(1);
                    return true;
                }
                else
                    return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public Boolean selectStation() {
        String sql="select id,password from login where Phone=? and Type=?";
        System.out.println(phone);
        System.out.println(type);
        System.out.println(password);
        Object[] params={phone,type};
        try {
            DatabaseExecute db = new DatabaseExecute();
            ResultSet rs = db.executeQuery(sql, params);
            if(rs.next()){
                if(password.equals(rs.getString(2))) {
                    System.out.println(rs.getString(2));
                    id=rs.getString(1);
                    String sql1="select name,address from stationinfo where id= ?";
                    Object[] params1={id};
                    ResultSet rs1=db.executeQuery(sql1,params1);
                    if(rs1.next()) {
                        name = rs1.getString(1);
                        address = rs1.getString(2);
                    }
                    return true;
                }
                else
                    return false;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }


}
