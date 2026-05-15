package com.nagpurproperty.NagpurProperty.Controller;

import com.nagpurproperty.NagpurProperty.DTO.DeviceTokenDto.DeviceTokenRequest;
import com.nagpurproperty.NagpurProperty.Service.DeviceTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


// this is controller store all type of user fcm token.
@RestController
@RequestMapping("/api")
public class DeviceTokenController {

        @Autowired
        private DeviceTokenService deviceTokenService;


        @PostMapping("/device-token")
        @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head','Employee','SuperEngineer')")
        public ResponseEntity<?> saveDeviceToken(@RequestBody DeviceTokenRequest deviceTokenRequest){
           deviceTokenService.saveDeviceToken(deviceTokenRequest);
           return ResponseEntity.ok("FCM token is save succefully.");
        }
}