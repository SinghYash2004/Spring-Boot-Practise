package in.YashPratapStrikes.profileDemo18.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("prod")
public class NotificationServiceImpl implements NotificationService{

    @Override
    public String sendNotification() {

        //basically yah ape koi business logic perform ho rhi hogi jaise email return karna etc, lekin abhi bass example
        // ke liye hum log bass ek String return kar derhe ha

        return "PRODUCTION MODE: Real notification sent" ;
    }
}
