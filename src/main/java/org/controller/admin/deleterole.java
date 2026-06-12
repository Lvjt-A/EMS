package org.controller.admin;

import org.database.DatabaseExecute;

import java.sql.SQLException;
import java.util.List;

public class deleterole {
    public boolean delete(List<String>idlist,List<String>idlistcus,List<String>idliststa){
        try{
            DatabaseExecute db=new DatabaseExecute();
            String sql = "DELETE FROM login WHERE id = ?";
            int l=db.executeBatch(sql,idlist);
            if(l==idlist.size()) {
                String sql1="delete from custominfo where id=?";
                int l1=db.executeBatch(sql1,idlistcus);
                if(l1!=idlistcus.size())
                    return false;
                String sql2="delete from stationinfo,where id=?";
                int l2=db.executeBatch(sql2,idliststa);
                if(l2!=idliststa.size())
                    return false;
                return true;
            }
            else
                return false;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
