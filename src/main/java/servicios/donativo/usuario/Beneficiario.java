package servicios.donativo.usuario;

import servicios.donativo.Donacion;
import servicios.donativo.Subcategoria;

import java.util.List;

public class Beneficiario extends Usuario{
  private String tipoDeEntidad 

  public Beneficiario(String nombre, String direccion, String tipoDocumento, String tipoDeEntidad, MedioDeContacto... contactos) {
          super(nombre, direccion, tipoDocumento, contactos);
          this.tipoDeEntidad = tipoDeEntidad;
      }
      
  
  public void pedirDonacion(List<Subcategoria> subcategoriasPedidas, String noSeQUeEsEsto){
      //TODO
  }

  public void recibirDonacion(Donacion unaDonacion) {
      //TODO
  }
  public void verDonaciones(){
      //TODO
  }
}
