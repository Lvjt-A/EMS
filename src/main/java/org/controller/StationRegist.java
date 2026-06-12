package org.controller;

import org.database.DatabaseExecute;
import org.entity.Station;

import java.sql.ResultSet;
import java.sql.SQLException;


public class StationRegist {

    public boolean addStation(Station station) {
        DatabaseExecute db = new DatabaseExecute();
        String id=null;
        try {
            String sql_id = "select SYSTEM.GET_FORMATTED_SEQUENCE() FROM login";
            ResultSet rs = db.executeQuerynox(sql_id);
            if(rs.next())
                id=rs.getString(1);
            System.out.println("ID: "+id);
            String sql_l="insert into custominfo (id) values (?)";
            Object[] params={id};
            int up=db.executeUpdate(sql_l,params);
            if(up<1)
                return false;
        }catch (SQLException e){
            e.printStackTrace();
        }
        try {
            Object[] params = {id,station.getpName(),station.getaddress(),station.getpPhone()};
            System.out.println("名字:"+station.getpName());

            Object[] params1={id,station.getpPhone(),station.getpPwd(),2};
            String sql1="insert into login (ID,Phone,Password,Type)"+"VALUES(?,?,?,?)";
            int inrow2=db.executeUpdate(sql1,params1);
            System.out.println("插入2："+inrow2);
            String sql = "INSERT INTO stationinfo (ID, Name,ADDRESS,PHONE) " + "VALUES(?,?,?,?)";
            int inrow1 = db.executeUpdate(sql, params);
            System.out.println("插入1："+inrow1);

            if(inrow1>=1&&inrow2>=1)
                return true;
            else
                return false;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

    public String selStation(String phone) {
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
