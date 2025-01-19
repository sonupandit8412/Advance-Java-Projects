package com.nt.test;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ReflectionAPI_Insertion {

	public static void main(String[] args) {
		try {
			//load the class
			Class c=Class.forName(args[0]);
			//create Object dynamically
			Object obj1=c.newInstance();
			System.out.println(obj1.toString());
			System.out.println("-------------------");
			Constructor cons[]=c.getDeclaredConstructors();
			Object obj2=cons[0].newInstance();     //0-param
			System.out.println("obj2 : "+obj2.toString());
			System.out.println("--------------------");
			Object obj3=cons[1].newInstance(10,20);
			System.out.println("obj3 : "+obj3.toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		
		}
	}

}
