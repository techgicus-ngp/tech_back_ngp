package com.nagpurproperty.NagpurProperty.Config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Bucket;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.StorageClient;
import com.google.firebase.messaging.FirebaseMessaging;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.beans.factory.annotation.Value;


import javax.annotation.PostConstruct;
import java.io.FileInputStream;
import java.io.IOException;


// initialize firebase in config class
@Configuration
public class FirebaseConfig {

    private static final Logger log = LoggerFactory.getLogger(FirebaseConfig.class);


    @Value("${firebase.storage.bucket}")
    private String storageBucket;

    @Bean
    public FirebaseApp firebaseApp() throws IOException {
        // If already initialized (e.g. hot reload), just return existing instance
        if (!FirebaseApp.getApps().isEmpty()) {
            log.info("FirebaseApp already initialized, reusing existing instance.");
            return FirebaseApp.getInstance();
        }

        // Use ClassPathResource — works both locally and in packaged JAR
        ClassPathResource resource = new ClassPathResource("firebase-adminsdk.json");

        FirebaseOptions options = FirebaseOptions.builder()
                .setCredentials(GoogleCredentials.fromStream(resource.getInputStream()))
                .setStorageBucket(storageBucket) // e.g. your-project-id.appspot.com
                .build();

        FirebaseApp app = FirebaseApp.initializeApp(options);
        log.info("FirebaseApp initialized. Project ID: {}", app.getOptions().getProjectId());
        return app;
    }

    // For push notifications
    @Bean
    public FirebaseMessaging firebaseMessaging(FirebaseApp firebaseApp) {
        return FirebaseMessaging.getInstance(firebaseApp);
    }

    // For image storage
    @Bean
    public Bucket firebaseStorage(FirebaseApp firebaseApp) {
        return StorageClient.getInstance(firebaseApp).bucket();
    }

//    @PostConstruct
//    public void init(){
//        try{
//          //  FileInputStream serviceAccount = new FileInputStream("src/main/resources/firebase-adminsdk.json");
//
//            ClassPathResource resource = new ClassPathResource("firebase-adminsdk.json");
//
//            FirebaseOptions options = new FirebaseOptions.Builder()
//                    .setCredentials(GoogleCredentials.fromStream(resource.getInputStream()))
//                    .build();
//
//            if (FirebaseApp.getApps().isEmpty()){
//                FirebaseApp.initializeApp(options);
//            }
//
//
//        }
//        catch (Exception e){
//            e.printStackTrace();
//        }
//    }
//
//    @Bean
//    public FirebaseMessaging firebaseMessaging() throws IOException {
//        // Replace this path with your actual Firebase service account key file
//        FileInputStream serviceAccount =
//                new FileInputStream("src/main/resources/firebase-adminsdk.json");
//
//        FirebaseOptions options = FirebaseOptions.builder()
//                .setCredentials(GoogleCredentials.fromStream(serviceAccount))
//                .build();
//
//        FirebaseApp app;
//        if (FirebaseApp.getApps().isEmpty()) {
//            app =   FirebaseApp.initializeApp(options);
//
//         //   log.info("backend project id : "+app.getOptions().getProjectId());
//
//        }
//        else {
//            app = FirebaseApp.getInstance();
//           // log.info("backend project id : "+app.getOptions().getProjectId());
//
//        }
//
//        return FirebaseMessaging.getInstance(app);
//    }
}