package org.controller;

import org.database.DatabaseExecute;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class getInfo {
    public List<String[]> getCustomer(){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from custominfo";
            ResultSet rs=db.executeQuerynox(sql);
            List<String[]> list = new ArrayList<>();
            while(rs.next()){
                String[] row=new String[]{rs.getString(1),rs.getString(2),"客户"};
                if(rs.getString(2)!=null)
                    list.add(row);
            }
            return list;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public List<String[]> getStation(){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select * from stationinfo";
            ResultSet rs=db.executeQuerynox(sql);
            List<String[]> list = new ArrayList<>();
            while(rs.next()){
                String[] row=new String[]{rs.getString(1),rs.getString(2),"快递站"};
                list.add(row);
            }
            return list;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
