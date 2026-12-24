package com.example.demo.service;

import java.util.Collections;

import org.springframework.stereotype.Service;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory; 


@Service
public class GoogleTokenVerifierService {

    private final String CLIENT_ID = "AIzaSyC1mC2tVsvsGaFyb901cxsPO819sXl19FI";

    public GoogleIdToken.Payload verifyToken(String idToken) throws Exception {

        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                new NetHttpTransport(),JacksonFactory.getDefaultInstance()
        ).setAudience(Collections.singletonList(CLIENT_ID)).build();
        
        GoogleIdToken googleIdToken = verifier.verify(idToken);

        if (googleIdToken != null) {
            return googleIdToken.getPayload();
        }
        return null;
    }
}

