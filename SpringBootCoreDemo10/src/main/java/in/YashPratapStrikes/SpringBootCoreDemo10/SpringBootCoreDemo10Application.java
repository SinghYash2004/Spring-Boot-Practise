package in.YashPratapStrikes.SpringBootCoreDemo10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import javax.security.auth.login.AppConfigurationEntry;

@SpringBootApplication
public class SpringBootCoreDemo10Application {

	public static void main(String[] args) {
		/*ApplicationContext context = */ SpringApplication.run(SpringBootCoreDemo10Application.class, args);

		//PaymentGateway paymentGateway = context.getBean(PaymentGateway.class);

//		paymentGateway.setType("Paytm");
//		paymentGateway.setRetryCount(5);

//		System.out.println("Type of Payment Gateway: "+paymentGateway.getType());
//		System.out.println("No. of Retry Counts: "+paymentGateway.getRetryCount());
//		System.out.println("Whether Payment is Enabled: " + paymentGateway.isEnabled());
//		System.out.println("Timeout in milliSeconds: " + paymentGateway.getTimeout());
	}

}
