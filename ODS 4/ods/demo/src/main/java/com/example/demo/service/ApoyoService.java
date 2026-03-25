package com.example.demo.service;

import com.example.demo.model.Apoyo;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Service;

@Service
public class ApoyoService {

    public String guardarApoyo(Apoyo apoyo) {

        Firestore db = FirestoreClient.getFirestore();

        try {
            db.collection("apoyos")
              .document()
              .set(apoyo);

            return "Solicitud de apoyo guardada correctamente";

        } catch (Exception e) {
            return "Error al guardar: " + e.getMessage();
        }
    }
}