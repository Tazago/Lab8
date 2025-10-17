package com.example.lab3;

public abstract class User {
    public String age;
    public String password;
    public String gender;
    public int getAge(){
        return age;
    }
    public String getGender(){
        return gender;
    }
    //setter
    public void setAge(int newAge){
        this.age = newAge;
    }
    public void setGender(String newGender){
        this.gender = newGender;
    }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }


//    public void searchName(){
//        System.out.println(name);
//        System.out.println(age);
//        System.out.println(gender);
//    }
}
