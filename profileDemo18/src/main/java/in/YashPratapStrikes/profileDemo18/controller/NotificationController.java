package in.YashPratapStrikes.profileDemo18.controller;

import in.YashPratapStrikes.profileDemo18.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/notification")
public class NotificationController {

    public NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<String> sendNotification(){
        String notification = notificationService.sendNotification();

        return ResponseEntity.ok(notification);
    }
}
