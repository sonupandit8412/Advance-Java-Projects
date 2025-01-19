package com.nt.beans;

import java.util.Date;

public class WishMassageGenrator {
    private Date date;
    
    public WishMassageGenrator() {
    	System.out.println("WishMassageGenrator 0-Param");
    }
    
    //setter method supporting setter injection
    public void setDate(Date date) {
    	this.date=date;
    }
    
    //Buseness Method
    public String genrateMassage(String user) {
    	//get cureent ours of the day
    	int hour=date.getHours();  //gives 0-23
    	
    	//genrate wish massage
    	if(hour<12)
    		return "Good Morning : "+user;
    	if(hour<16)
    		return "Good Afternonn : "+user;
    	if(hour<20)
    		return "Good evening : "+user;
    
    	else
    		return "Good night : "+user;
    	  
    }
}








