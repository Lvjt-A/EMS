package org.controller.Customer;

import org.database.DatabaseExecute;

import javax.xml.crypto.Data;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.SQLException;

public class changeCustomInfo {
    public changeCustomInfo(String id, String name, String phone, String pwd){
        try {
            DatabaseExecute db=new DatabaseExecute();
            if(name==null&&phone==null)
                return;
            if (name != null && phone != null && pwd != null) {
                Object[] params1 = {name,id};
                String sql = "update custominfo set name=? and photo=? where id= ?";
                Object[] params2 = {phone, id};
                String sql1 = "update login set phone=? where id=? and type=3";
                int get1=db.executeUpdate(sql,params1);
                if(get1>=1)
                    System.out.println("get1yes");
                int get2=db.executeUpdate(sql1,params2);
                if(get2>=1)
                    System.out.println("get2yes");
            }else if(name==null&&phone!=null){
                Object[] params1 = {id};
                String sql = "update custominfo set  photo=? where id= ?";
                Object[] params2 = {phone, id};
                String sql1 = "update login set phone=? where id=? and type=3";
                int get1=db.executeUpdate(sql,params1);
                if(get1>=1)
                    System.out.println("get1yes");
                int get2=db.executeUpdate(sql1,params2);
                if(get2>=1)
                    System.out.println("get2yes");
            }else if(name!=null&&phone!=null){
                Object[] params1 = {name, id};
                String sql = "update custominfo set name=? where id= ?";
                Object[] params2 = {phone, id};
                String sql1 = "update login set phone=? where id=? and type=3";
                int get1=db.executeUpdate(sql,params1);
                if(get1>=1)
                    System.out.println("get1yes");
                int get2=db.executeUpdate(sql1,params2);
                if(get2>=1)
                    System.out.println("get2yes");
            }else if(name!=null&&phone==null){
                Object[] params1 = {name, id};
                String sql = "update custominfo set name=?  where id= ?";
                int get1=db.executeUpdate(sql,params1);
                if(get1>=1)
                    System.out.println("get1yes");
            }
            String sql="update login set pwd=? where id=?";
            Object[] params={pwd,id};
            int get=db.executeUpdate(sql,params);
            if(get>=1)
                System.out.println("yes");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
