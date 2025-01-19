package com.nt.test;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.FileSystemResource;

import com.nt.beans.WishMassageGenrator;

public class SetterInjectionTest {

	public static void main(String[] args) {
		//hold the name and location of spring bean 
		                      // configration in resource object
        FileSystemResource res=new FileSystemResource("src/main/java/com/nt/cfgs/applicationContext.xml");
        
        System.out.println("--------------------");
        //create bean fectory spring container (IOC container)
        XmlBeanFactory factory=new XmlBeanFactory(res);
        
        //get target Spring bean class object injected with dependent spring bean class object
        Object object=factory.getBean("wmg");
        
        System.out.println("--------------------");
        //type casting
        WishMassageGenrator genrator=(WishMassageGenrator)object;
        System.out.println("--------------------");
        
        //invoke the vB.method
        String msg=genrator.genrateMassage("raja");
        System.out.println("Wish massage is : "+msg);
	}

}
