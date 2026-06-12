package org.controller;

import org.database.DatabaseExecute;

import java.awt.*;
import java.util.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class getStationName {
    public List<String> getName(){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql="select name from stationinfo";
            ResultSet rs=db.executeQuerynox(sql);
            List<String> nameList = new ArrayList<>();
            while(rs.next()){
                nameList.add(rs.getString(1));
            }
            return nameList;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
