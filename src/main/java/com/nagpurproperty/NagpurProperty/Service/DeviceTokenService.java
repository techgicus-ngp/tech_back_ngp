package com.nagpurproperty.NagpurProperty.Service;

import com.nagpurproperty.NagpurProperty.DTO.DeviceTokenDto.DeviceTokenRequest;
import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import com.nagpurproperty.NagpurProperty.Exception.DuplicatedFcmTokenException;
import com.nagpurproperty.NagpurProperty.Repository.DeviceTokenRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeviceTokenService {

      @Autowired
      private DeviceTokenRepository deviceTokenRepository;

      private Logger logger = LoggerFactory.getLogger(DeviceTokenService.class);


      public void saveDeviceToken(DeviceTokenRequest deviceTokenRequest){

          boolean isDeviceTokenOfUserExit = deviceTokenRepository.existsByFcmTokenAndOwnerIdAndOwnerType(deviceTokenRequest.getFcmToken(),deviceTokenRequest.getOwnerId(),deviceTokenRequest.getOwnerType().trim().toUpperCase());

          logger.info("The device token is : "+deviceTokenRequest.getFcmToken());
          logger.info("is exit in the database : "+isDeviceTokenOfUserExit);

         if (!isDeviceTokenOfUserExit){
             DeviceToken deviceToken = new DeviceToken();
             deviceToken.setFcmToken(deviceTokenRequest.getFcmToken());
             deviceToken.setOwnerId(deviceTokenRequest.getOwnerId());
             deviceToken.setOwnerType(deviceTokenRequest.getOwnerType().trim().toUpperCase());

             deviceTokenRepository.save(deviceToken);

             return;
         }
         throw new DuplicatedFcmTokenException("The device token alredy exits");
      }
}