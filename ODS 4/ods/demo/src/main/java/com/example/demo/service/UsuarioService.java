package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Service
public class UsuarioService {

    private static final String COLLECTION_NAME = "usuarios";
    private final BCryptPasswordEncoder passwordEncoder;

    public UsuarioService(BCryptPasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    // REGISTRO
public String guardarUsuario(Usuario usuario)
        throws ExecutionException, InterruptedException {

    Firestore db = FirestoreClient.getFirestore();

    // 🔥 VALIDACIÓN
    if(usuario.getCorreo() == null || usuario.getPassword() == null){
        throw new RuntimeException("Datos incompletos");
    }

    // 🔥 NORMALIZAR
    usuario.setCorreo(usuario.getCorreo().trim().toLowerCase());

    // 🔐 HASH
    String passwordHasheada =
            passwordEncoder.encode(usuario.getPassword());

    usuario.setPassword(passwordHasheada);

    // 🔥 GUARDAR
    db.collection(COLLECTION_NAME).add(usuario).get();

    return "Usuario registrado correctamente";
}
    // 🔐 LOGIN (AQUÍ VA validarLogin)
   public String validarLogin(String correo, String password)
        throws ExecutionException, InterruptedException {

    Firestore db = FirestoreClient.getFirestore();

    correo = correo.trim().toLowerCase();
    password = password.trim();

    Query query = db.collection("usuarios")
            .whereEqualTo("correo", correo);

    ApiFuture<QuerySnapshot> querySnapshot = query.get();
    List<QueryDocumentSnapshot> documents =
            querySnapshot.get().getDocuments();

    if (documents.isEmpty()) {
        return "Error: Usuario no encontrado";
    }

    Usuario usuario = documents.get(0).toObject(Usuario.class);

    System.out.println("Ingresado: " + password);
    System.out.println("En BD: " + usuario.getPassword());

    if (passwordEncoder.matches(password, usuario.getPassword())) {
        return "Login exitoso para " + usuario.getNombre();
    } else {
        return "Error: Credenciales incorrectas";
    }

    
}


}