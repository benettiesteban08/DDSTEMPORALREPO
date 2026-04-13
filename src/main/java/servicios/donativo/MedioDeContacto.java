package servicios.donativo;

public enum TipoMedioContacto{
    EMAIL,
    TELEFONO,
    CELULAR
}  

public class MedioDeContacto{
    private TipoMedioContacto tipoDeMedio;
    private String infoMedio;

    public MedioDeContacto(TipoMedioContacto tipoDeMedio, String infoMedio){
        this.tipoDeMedio = tipoDeMedio;
        this.infoMedio = infoMedio;
    }
}
