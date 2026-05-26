package com.cdac.filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter("/login")
public class ModifyRequestFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		System.out.println("Currently inside: ModifyRequestFilter");
		
		String username = request.getParameter("username");
		
		if(username != null) {
			username = username.toUpperCase();
			request.setAttribute("modifiedUsername", username);
		}
		System.out.println("Modified User name:: "+username);
		
		chain.doFilter(request, response);
	}
}