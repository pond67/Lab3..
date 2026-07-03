package com.example.lab33;

public class Note {
    //Attribute
    String title;
    String content;
    String createDate;

    //Method
    void getSummary(){
        System.out.println(title+ content+ createDate);
    }
}
