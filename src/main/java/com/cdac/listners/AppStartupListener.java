package com.cdac.listners;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppStartupListener implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		System.out.println("Application Started!!!!");
		
		System.out.println("Loading Database Config....");
		
		System.out.println("Initializing Cache!!!");
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
       System.out.println("Application Stopped!!!!");
		
		System.out.println("Cleanig Resources!!!");
	}

}