package org.controller.Customer;

import org.database.DatabaseExecute;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class getCustompackage {
    public boolean getpackage(String id,ResultSet rs){
        try{
            DatabaseExecute db=new DatabaseExecute();
            rs.beforeFirst();
            String sql="delete from goods_info_receive where id = ?";
            String sql1="insert into goods_info_finish (id,FromAdd,ToAdd,ToStationid,ToPhone,UserId,Time) values (?,?,?,?,?,?,?)";
            while(rs.next()){
                System.out.println(rs.getString(1));
                Object[] params={rs.getString(1)};
                int up=db.executeUpdate(sql,params);
                LocalDateTime now = LocalDateTime.now();
                Timestamp timestamp=Timestamp.valueOf(now);
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
                String timePart = now.format(timeFormatter);
                if(up>=1)
                    System.out.println(rs.getString(1)+"yes");
                Object[] params1={rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),id,timestamp};
                int up1=db.executeUpdate(sql1,params1);
                if(up1>=1)
                    System.out.println("yesyes");
                if(up>=1&&up1>=1){
                    int s=1;
                }else
                    return false;
            }
            return true;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
