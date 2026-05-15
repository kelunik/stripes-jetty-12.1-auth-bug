package com.example.auth;

import java.security.Principal;

import javax.security.auth.Subject;

import org.eclipse.jetty.security.AuthenticationState;
import org.eclipse.jetty.security.EmptyLoginService;
import org.eclipse.jetty.security.UserIdentity;
import org.eclipse.jetty.security.authentication.LoginAuthenticator;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.util.Callback;


public class SimpleAuthenticator extends LoginAuthenticator {

   public SimpleAuthenticator() {
      _loginService = new EmptyLoginService();
   }

   @Override
   public String getAuthenticationType() {
      return "SIMPLE";
   }

   @Override
   public void setConfiguration( Configuration configuration ) {}

   @Override
   public AuthenticationState validateRequest( Request request, Response response, Callback callback ) {
      String query = request.getHttpURI().getQuery();

      // This simulates a condition for the authenticator, e.g. client IP restriction
      if ( query != null && query.contains("skip-auth") ) {
         Response.writeError(request, response, callback, 403);
         return AuthenticationState.SEND_FAILURE;
      }

      Subject subject = new Subject();
      Principal principal = () -> "user";
      subject.getPrincipals().add(principal);
      subject.setReadOnly();

      UserIdentity identity = new org.eclipse.jetty.security.internal.DefaultUserIdentity(subject, principal, new String[] { "user" });

      return new UserAuthenticationSucceeded(SimpleAuthenticator.this.getAuthenticationType(), identity);
   }
}
