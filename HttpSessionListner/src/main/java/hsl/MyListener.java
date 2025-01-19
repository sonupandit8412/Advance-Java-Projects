package hsl;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

/**
 * Application Lifecycle Listener implementation class MyListener
 *
 */
public class MyListener implements HttpSessionListener {
    int count =0;
    public void sessionCreated(HttpSessionEvent se)  { 
         count++;
         HttpSession hs=se.getSession();
         hs.setAttribute("user", count);
    }
      
	
    public void sessionDestroyed(HttpSessionEvent se)  { 
         count--;
         HttpSession hs=se.getSession();
         hs.setAttribute("user",count);
    }
	
}
