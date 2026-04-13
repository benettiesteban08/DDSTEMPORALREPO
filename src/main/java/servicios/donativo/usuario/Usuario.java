package servicios.donativo.usuario;


import servicios.donativo.MedioDeContacto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Usuario {

    private String nombre;
    private String direccion;
    private String tipoDocumento;
    private List<MedioDeContacto> mediosDeContacto;

    public Usuario(String nombre, String direccion, String tipoDocumento, MedioDeContacto... contactos) {

        this.nombre = nombre;
        this.direccion = direccion;
        this.tipoDocumento = tipoDocumento;
        this.mediosDeContacto = new ArrayList<>();
        if (contactos.length == 0){
            System.out.println("ERROR, FALTA MEDIO DE CONTACTO");
        }
        /**if (contactos.length == 0){
            throw new IllegalArgumentException("ERROR, FALTA MEDIO DE CONTACTO");
        } ?)idk me lo corrigió GPT*/
        this.mediosDeContacto.addAll(Arrays.asList(contactos));

    }


    public void registrarse(){
        //TODO
    }

    public void iniciarSesion(){
        //TODO
    }
}

