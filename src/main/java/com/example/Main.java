package com.example;

import org.eclipse.jetty.ee10.webapp.WebAppContext;
import org.eclipse.jetty.security.Constraint;
import org.eclipse.jetty.security.SecurityHandler;
import org.eclipse.jetty.server.Server;

import com.example.auth.SimpleAuthenticator;


public class Main {

   static void main() throws Exception {
      Server server = new Server(8080);

      WebAppContext webapp = new WebAppContext();
      webapp.setContextPath("/");
      webapp.setBaseResourceAsString("src/main/webapp");

      SecurityHandler.PathMapped security = new SecurityHandler.PathMapped();
      security.setAuthenticator(new SimpleAuthenticator());
      security.put("/example.action", Constraint.ALLOWED);
      security.put("/*", Constraint.ANY_USER);
      webapp.setSecurityHandler(security);

      server.setHandler(webapp);
      server.start();

      IO.println("Server running at http://localhost:8080/example.action");

      server.join();
   }
}
