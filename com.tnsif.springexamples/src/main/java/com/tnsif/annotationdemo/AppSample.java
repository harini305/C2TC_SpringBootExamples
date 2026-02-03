package com.tnsif.annotationdemo;



	import org.springframework.context.ApplicationContext;
	import org.springframework.context.annotation.AnnotationConfigApplicationContext;

	public class AppSample 
	{
	    public static void main( String[] args )
	    {
	       ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);
	       
	       StudentService service = context.getBean(StudentService.class);
	       
	       service.displayStudent();
	       
	       
	    }
	}
