package com.example.lab3;

public class UserName extends User {
    public String age;
    public String userName;
    public String getUserName(){
        return userName;
    }

    //setter
    public void setUserName(String Name){
        this.userName = Name;
    }

    private  String getSummary(){
        return userName+":"+age+"("+gender+")";
    }
}
