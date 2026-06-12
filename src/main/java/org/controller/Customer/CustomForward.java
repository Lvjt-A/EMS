package org.controller.Customer;

import org.database.DatabaseExecute;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class CustomForward {
    public boolean customsend(String sendname,String recivename,String sendaddress,String reciveaddress,String sensphone,String recivephone,String recivestation){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sqlgetsid="select id from stationinfo where name=?";
            Object[] params1={recivestation};
            ResultSet rs=db.executeQuery(sqlgetsid,params1);
            String stationid=null;
            if(rs.next())
                stationid=rs.getString(1);
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            String timePart = now.format(timeFormatter);
            Timestamp timestamp=Timestamp.valueOf(now);

            Random random = new Random();
            int randomNum = random.nextInt(10000); // 生成0-9999的随机数
            String randomPart = String.format("%04d", randomNum); // 补零到4位

            // 拼接快递单号
            String expressId = timePart + randomPart;

            // 输出结果
            System.out.println("当前时间：" + timePart);
            System.out.println("快递单号：" + expressId);


            String sql="insert into goods_info_send (id,FromADD,ToADD,ToStationID,FromPhone,ToPhone,Time) values (?,?,?,?,?,?,?)";
            Object[] params={expressId,sendaddress,reciveaddress,stationid,sensphone,recivephone,timestamp};
            int up=db.executeUpdate(sql,params);
            if(up>=1)
                return true;

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
