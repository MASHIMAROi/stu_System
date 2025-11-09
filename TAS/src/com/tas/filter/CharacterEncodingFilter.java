package com.tas.filter;

import java.io.IOException;

import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.http.HttpServletRequest;

@WebFilter(filterName ="encodingFilter",urlPatterns= {"/*"},
	initParams = {
			@WebInitParam(name="encoding",value="UTF-8")},
	dispatcherTypes= {
			DispatcherType.REQUEST,
			DispatcherType.FORWARD,
			DispatcherType.INCLUDE
})
public class CharacterEncodingFilter implements Filter {
	protected FilterConfig config =null;
	protected String encoding=null;
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req =(HttpServletRequest) request;
		String contextPath =req.getContextPath();
		String reqUrl ="";
		if(contextPath.equals("/")) {
			reqUrl =req.getRequestURI();
		}else{
			reqUrl =req.getRequestURI().substring(contextPath.length());
		}
		reqUrl =reqUrl.toLowerCase();
		if(reqUrl.endsWith(".css")
				|| reqUrl.endsWith(".js")
				|| reqUrl.endsWith(".html")
				|| reqUrl.endsWith(".gif")
				|| reqUrl.endsWith(".jpg")
				|| reqUrl.endsWith(".png")) {
			chain.doFilter(request, response);//===
			return;
		}
		if(this.encoding!=null) {
			request.setCharacterEncoding(encoding);
			response.setContentType("text/html; charset="+encoding);
		}
		chain.doFilter(request, response);//===
	}
	@Override
	public void destroy() {
		this.config=null;
		this.encoding=null;
	}
	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		this.config=filterConfig;
		this.encoding=config.getInitParameter("encoding");
	}
	
	
}









































