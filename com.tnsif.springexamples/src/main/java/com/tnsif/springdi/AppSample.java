package com.tnsif.springdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppSample 
{
    public static void main( String[] args )
    {
       ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
       
       CarSample c = (CarSample)context.getBean("car");
       
       System.out.println("Car has a wheel size of: "+c.getWheelObj().getWheelsize());
    }
}
