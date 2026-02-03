package com.tnsif.springioc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppSample
{
    public static void main( String[] args )
   
    {
    	//Load Spring XML Configuration
       ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
       
       //Get the welcome bean from Spring container
       BG_FlightSample obj = (BG_FlightSample)context.getBean("welcome");
       
       //Display the injected message
       System.out.println(obj.getMessage());
    }
}
