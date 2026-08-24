package vn.edu.eaut.lab10.filter;
import jakarta.servlet.*; import jakarta.servlet.http.*; import java.io.*;
public class AuthenticationFilter implements Filter { public void doFilter(ServletRequest a,ServletResponse b,FilterChain c)throws IOException,ServletException{HttpServletRequest r=(HttpServletRequest)a;HttpServletResponse s=(HttpServletResponse)b;if(r.getSession(false)==null||r.getSession(false).getAttribute("currentUser")==null){s.sendRedirect(r.getContextPath()+"/login.jsp");return;}c.doFilter(a,b);} }
