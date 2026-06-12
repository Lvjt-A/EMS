package org.controller;

import org.database.DatabaseExecute;
import org.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerRegist extends DatabaseExecute {


    public boolean addCustomer(Customer customer) {
        DatabaseExecute db = new DatabaseExecute();
        String id=null;
        try {
            String sql_id = "select SYSTEM.GET_FORMATTED_SEQUENCE() FROM login";
            ResultSet rs = db.executeQuerynox(sql_id);
            if(rs.next())
                id=rs.getString(1);
            System.out.println("ID: "+id);

        }catch (SQLException e){
            e.printStackTrace();
        }
        try {
            Object[] params = {id,customer.getpName()};
            String sql = "INSERT INTO custominfo (ID, Name) " + "VALUES(?,?)";
            int inrow1 = db.executeUpdate(sql, params);
            System.out.println("插入1："+inrow1);
            Object[] params1={id,customer.getpPhone(),customer.getpPwd(),3};
            String sql1="insert into login (ID,Phone,Password,Type)"+"VALUES(?,?,?,?)";
            int inrow2=db.executeUpdate(sql1,params1);
            System.out.println("插入2："+inrow2);
            if(inrow1>=1&&inrow2>=1)
                return true;
            else
                return false;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public String selCustomer(String phone) {
        DatabaseExecute db=new DatabaseExecute();
        try {
            String sql = "select * from login where Phone=?";
            Object[] param={phone};
            ResultSet rs=db.executeQuery(sql,param);
            if(rs.next())
                return rs.getString(1);

        }catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}
