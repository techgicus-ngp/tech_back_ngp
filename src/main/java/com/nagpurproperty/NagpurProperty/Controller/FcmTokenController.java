package com.nagpurproperty.NagpurProperty.Controller;



import com.nagpurproperty.NagpurProperty.DTO.FcmTokenDto.FcmTokenRequest;
import com.nagpurproperty.NagpurProperty.Service.FcmTokenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


// this controller save fcm token of partner.
@RestController
@RequestMapping("/api")
public class FcmTokenController {

    private FcmTokenService fcmTokenService;

    public FcmTokenController(FcmTokenService fcmTokenService) {
        this.fcmTokenService = fcmTokenService;
    }

    private Logger logger = LoggerFactory.getLogger(FcmTokenController.class);


    @PostMapping("/save-fcm-token")
    @PreAuthorize("hasRole('Partner')")
    public ResponseEntity<?> registerFcmToken(@RequestBody FcmTokenRequest fcmTokenRequest){
        logger.info("Fcm request userId : "+fcmTokenRequest.getUserId());
        logger.info("Fcm request fcmtoken : "+fcmTokenRequest.getFcmToken());
       fcmTokenService.saveToken(fcmTokenRequest.getUserId(),fcmTokenRequest.getFcmToken());
       return ResponseEntity.ok("FCM token saved successfully.");
    }

}