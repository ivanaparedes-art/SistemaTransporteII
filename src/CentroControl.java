import java.util.ArrayList;

/**
 * Esta clase es el centro de control de todas las clases
 * Contiene metodos para registrar, monitorear y ubicarlos
 *
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 */


//Composicion
public class CentroControl {
    private ArrayList<Vehiculo> flota;

    /**
     * Constructor de la clase
     */

    public CentroControl(){
        flota = new ArrayList<>();
    }
    //Agregacion
    public void registrarUnidad(Vehiculo v){
        flota.add(v);
    }
    //Polimorfismo
    public void monitorearFlota(){
        for (Vehiculo v : flota){
            v.patronMovimiento();

            //Verificar si es conectable
            if (v instanceof IConectable){
                ((IConectable) v).sincrinizarGPS();
            }
        }

    }
}

