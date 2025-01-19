package com.nt.test;

public class Test {
     private int a;
     private int b;
     
     public Test()
     {
    	 System.out.println("Test::0-param constructor");
     }

	//alter+shift+s,o
     public Test(int a,int b) {
    	 System.out.println("Test:: 2-param constructor");
    	 this.a=a;
    	 this.b=b;
     }
     
     //alter+shift+s,s
     public String toString() {
    	 return "Test[a="+a+",b="+b+"]";
     }
     
     
}
