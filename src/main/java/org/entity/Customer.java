package org.entity;

public class Customer {
    private String pName=null;
    private String pPhone=null;
    private String pPwd=null;
    private String pId=null;

    public String getpId(){
        return pId;
    }
    public String getpName(){
        return pName;
    }
    public String getpPhone(){
        return pPhone;
    }
    public String getpPwd(){
        return pPwd;
    }

    public void setpName(String name){
        pName=name;
    }
    public void setpPhone(String phone){
        pPhone=phone;
    }
    public void setpPwd(String pwd){
        pPwd=pwd;
    }

}
