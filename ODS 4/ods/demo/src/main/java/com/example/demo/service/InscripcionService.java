package com.example.demo.service;

import com.example.demo.model.Inscripcion;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Service;

@Service
public class InscripcionService {

    public String guardarInscripcion(Inscripcion inscripcion) {

        Firestore db = FirestoreClient.getFirestore();

        try {
            db.collection("inscripciones")
              .document()
              .set(inscripcion);

            return "Inscripción guardada correctamente";

        } catch (Exception e) {
            return "Error al guardar: " + e.getMessage();
        }
    }
}