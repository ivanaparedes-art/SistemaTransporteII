/**
 * Esta clase hereda y sobreescribe los metodos de la clase
 *
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 */

public class CamionAutonomo extends Vehiculo{

    /**
     * Constructor de la clase
     * @param id : identificador del camion
     */

    public CamionAutonomo (String id, String tipo, boolean conectable){

        super(id, tipo,  conectable);
    }

    /**
     * Sobreescritura de los metodos de la clase vehiculo
     */
    @Override
    public void patronMovimiento(){

        System.out.println("El camion se desplaza por carretera");
    }

}
