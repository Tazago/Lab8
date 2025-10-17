package com.example.lab3;

public abstract class Note {
    public String title;
    public String createdDate;
    public String textContent;

    //getter
    public String getTitle(){
        return title;
    }
    public String getCreatedDate(){
        return createdDate;
    }
    //setter
    public void setTitle(String newTitle){
        this.title = newTitle;
    }
    public void setCreatedDate(String newCreatedDate){
        this.createdDate = newCreatedDate;
    }
    public String getTextContent(){
        return textContent;
    }

    //setter
    public void setTextContent(String newContent){
        this.textContent = newContent;
    }

    public   String getSummary(){
        return title+":"+textContent+"("+createdDate+")";
    }

}
