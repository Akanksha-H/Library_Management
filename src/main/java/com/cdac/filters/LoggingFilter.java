package com.cdac.filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;

@WebFilter("/*")
public class LoggingFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		System.out.println("Currently inside logging filter:: ");
		HttpServletRequest req = (HttpServletRequest)request;
		System.out.println("Current Request url "+req.getRequestURI());
		System.out.println("Before Servlet Execution");
		chain.doFilter(request, response);
		System.out.println("After Servlet Execution");
	}
	
	

}