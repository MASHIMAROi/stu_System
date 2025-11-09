package com.tas.intercepter;

import java.io.PrintWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.HandlerInterceptor;

public class LoginIntercepter implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		if(request.getSession().getAttribute("user")==null) {
			String url = request.getContextPath()+"/login.html";
			
			PrintWriter out = response.getWriter();
			
			out.write("<script>");
			out.write( "top.location.href='" + url + "';");
			out.write("</script>");
			
			return false;
			
		}
		
		return true;
	}
	
}
