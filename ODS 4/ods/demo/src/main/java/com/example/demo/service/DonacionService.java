package com.example.demo.service;

import com.example.demo.model.*;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.stereotype.Service;

@Service
public class DonacionService {

    public String guardarApoyo(DonacionApoyo apoyo){

        Firestore db = FirestoreClient.getFirestore();

        try{
            db.collection("donaciones_apoyo")
              .document()
              .set(apoyo);

            return "Solicitud guardada en Firebase";

        }catch(Exception e){
            return "Error: " + e.getMessage();
        }
    }

    public String guardarDonacion(Donacion donacion){

        Firestore db = FirestoreClient.getFirestore();

        try{
            db.collection("donaciones")
              .document()
              .set(donacion);

            return "Donación guardada en Firebase";

        }catch(Exception e){
            return "Error: " + e.getMessage();
        }
    }

    public String guardarDonacionDinero(DonacionDinero dinero){

        Firestore db = FirestoreClient.getFirestore();

        try{
            db.collection("donaciones_dinero")
              .document()
              .set(dinero);

            return "Donación monetaria guardada";

        }catch(Exception e){
            return "Error: " + e.getMessage();
        }
    }
}