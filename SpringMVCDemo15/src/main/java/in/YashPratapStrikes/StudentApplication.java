package in.YashPratapStrikes;

import in.YashPratapStrikes.config.WebConfig;
import jdk.swing.interop.DispatcherWrapper;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class StudentApplication {
    static void main() throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        //Iska use Java code ke through Apache Tomcat server ka object create karne ke liye hota hai,
        // jisse hum Tomcat ko programmatically configure aur start kar sakte hain.

        tomcat.setPort(8080);
        //iska use Tomcat server ka port number 8080 set karne ke liye hota hai, jiske through server HTTP requests receive kar sakta hai

        tomcat.getConnector();
        //Iska use Tomcat ka Connector obtain karne ke liye hota hai, jo HTTP requests ko receive karne ke liye port (jaise 8080) par listen karta hai.
        //Tomcat ka Connector ek component hota hai jo client (browser) se aane wali HTTP requests ko receive karta hai aur response wapas client tak pahunchane mein help karta hai.
        //Example: Jab hum http://localhost:8080 open karte ho, toh Tomcat ka Connector port 8080 par aane wali request ko accept karta hai aur aage processing ke liye Tomcat ko deta hai.

        String contextPath = "";
        //Web application ka context ki path set karta hai. Empty string ("") ka matlab hai application root path par access hogi, jaise http://localhost:8080/.

        String baseDoc = new File("src/main/webapp")
                .getAbsolutePath();
        //src/main/webapp folder ka complete (absolute) path nikalta hai. Is folder mein web application ki files, jaise HTML, CSS aur JSP, ho sakti hain.
        //docBase us actual folder ka path hai jahan humari web application ki files rakhi hoti hain, jaise HTML, CSS, JSP etc.
        //Jab hum Tomcat mein koi Context add karte ho, toh Tomcat ko batana hota hai ki us web application ki files kis folder mein hain.

        Context context = tomcat.addContext(contextPath, baseDoc);
        //Tomcat mein web application ka Context add karta hai, jisme contextPath application ka URL path aur docBase uski files ki location batata hai.
        //Context Tomcat ke andar humari ek web application ko represent karta hai. Ismein application ka URL path, files ki location aur us application se related configuration hoti hai.
        //Tomcat ko batana padta hai ki kaunsi web application run karni hai aur uski files kahan hain, taaki woh incoming requests ko sahi application tak pahucha sake.

        AnnotationConfigWebApplicationContext springContext =
                new AnnotationConfigWebApplicationContext();
        //Spring ka web application context object create karta hai, jo web application ke beans aur configuration ko manage karta hai.

        springContext.register(WebConfig.class);
        //Spring ko batata hai ki WebConfig.class mein di gayi configuration ko register karna hai, taaki Spring usse process kar sake.

        DispatcherServlet dispatcherServlet =
                new DispatcherServlet(springContext);
        //Spring ka DispatcherServlet create karta hai aur use springContext deta hai, taaki woh Spring ke controllers aur configuration ke saath kaam kar sake.

        Tomcat.addServlet(
                context, "dispatcherServlet", dispatcherServlet);
        //DispatcherServlet ko Tomcat ke web application context mein register karta hai, jisse Tomcat us servlet ko manage kar sake.

        context.addServletMappingDecoded("/", "dispatcherServlet");
        //"/" URL pattern ko dispatcherServlet ke saath map karta hai, taaki application par aane wali requests ko DispatcherServlet handle kar sake, jab tak koi more-specific mapping apply na ho.

        tomcat.start();
        //Tomcat server ko start karta hai, jisse woh configured port par requests accept karna shuru kar sake.

        System.out.println("Tomcat Started on port 8080");

        tomcat.getServer().await();
        //Main thread ko wait karata hai, taaki Java program turant terminate na ho aur Tomcat requests handle karta rahe.
    }

}
