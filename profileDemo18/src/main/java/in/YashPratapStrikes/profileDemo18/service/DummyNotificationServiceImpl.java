package in.YashPratapStrikes.profileDemo18.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"dev", "default", "staging"})
public class DummyNotificationServiceImpl implements NotificationService{

    @Override
    public String sendNotification() {

        //no real notification is sent, this is ust for development phase

        return "DEV MODE: Notification not actually sent.";
    }
}
