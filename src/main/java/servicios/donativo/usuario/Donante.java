package servicios.donativo.usuario;
import servicios.donativo.MedioDeContacto;

public abstract class Donante extends Usuario {

    public Donante(String nombre, String direccion, String tipoDocumento, MedioDeContacto... contactos) {
            super(nombre, direccion, tipoDocumento, contactos);
    }
    public void verHistorialDonaciones(){
        //TODO
    }

}
