package com.cdac.listners;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener implements HttpSessionListener {
	
	static int activeUserCount =0;
	
	@Override
	public void sessionCreated(HttpSessionEvent se) {
		activeUserCount++;
		System.out.println("New user logged in");
		System.out.println("Current Active User Count:: "+activeUserCount);
	}
	
	@Override
	public void sessionDestroyed(HttpSessionEvent se) {
		activeUserCount--;
		System.out.println("User logged out!!!");
		System.out.println("Current Active User Count:: "+activeUserCount);
	}

}