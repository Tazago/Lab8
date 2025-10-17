package com.example.lab3;

import java.util.Date;
import java.util.List;

public class CheckListNote extends Note{
    public List<String> items;

    public CheckListNote(String title, Date createdDate, List<String> items) {
        super();
    }

    public  String getSummary(){
        String strItem = "";
        int noOflist = items.size();
        for (int i=0 ; i<noOflist ; i++){
            strItem = strItem+items.get(i);
        }
        return title+":"+strItem+"("+createdDate+")";
    }
}
