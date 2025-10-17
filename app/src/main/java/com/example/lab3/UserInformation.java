package com.example.lab3;

import java.util.List;

public class UserInformation extends User {
    private List<String> Information;

    public String getSummary() {
        String strInfo = "";
        int noOfinfo = Information.size();
        for (int i = 0; i < noOfinfo; i++) {
            strInfo = strInfo + Information.get(i);
        }
        return age + ":" + strInfo + "(" + gender + ")";
    }
}
