package org.entity;

public class Station {
    private String pName=null;
    private String pPhone=null;
    private String pPwd=null;
    private String pACPWD=null;
    private String pId=null;
    private String paddress=null;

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
    public String getpACPWD(){
        return pACPWD;
    }
    public  String getaddress(){ return paddress;}


    public void setpName(String name){
        pName=name;
    }
    public void setpPhone(String phone){
        pPhone=phone;
    }
    public void setpPwd(String pwd){
        pPwd=pwd;
    }
    public void setPaddress(String address){paddress=address;}
    public void setpId(String id){
        pId=id;
    }
}
