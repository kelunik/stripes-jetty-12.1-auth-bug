package com.example.action;

import org.stripesframework.web.action.ActionBean;
import org.stripesframework.web.action.ActionBeanContext;
import org.stripesframework.web.action.DefaultHandler;
import org.stripesframework.web.action.RedirectResolution;
import org.stripesframework.web.action.Resolution;
import org.stripesframework.web.action.StreamingResolution;
import org.stripesframework.web.action.UrlBinding;
import org.stripesframework.web.controller.FlashScope;


@UrlBinding("/example.action")
public class ExampleActionBean implements ActionBean {

   private ActionBeanContext context;

   @Override
   public ActionBeanContext getContext() {
      return context;
   }

   @DefaultHandler
   public Resolution index() {
      // The flash scope here is important to trigger the regression
      FlashScope flashScope = FlashScope.getCurrent(context.getRequest(), true);
      flashScope.put("hello", "world");

      return new RedirectResolution(ExampleActionBean.class, "show");
   }

   @Override
   public void setContext( ActionBeanContext context ) {
      this.context = context;
   }

   public Resolution show() {
      return new StreamingResolution("text/html", """
            <p>Hello, world!</p>
            
            <ul>
               <li><a href="/example.action">Flash-scope redirect</a></li>
               <li><a href="/example.action?skip-auth">Skip authentication</a></li>
            </ul>
            
            """);
   }
}
