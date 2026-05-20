/**
 * Esta clase hereda de @link Vehiculo
 * y luego implementa
 *
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 */

public abstract class Vehiculo {
    /*Constructor de la clase Vehiculo
               PRACTICA 1
            * @param id : identificador de los vehiculos
               PRACTICA 2
            * @param conectable : si el vehiculo puede conectarse al sistema o no
              @param tipo :
            */
    private String id;
    private boolean conectable;
    private String tipo;



    public Vehiculo(String id, String tipo, boolean conectable){

        this.id = id;
        this.tipo = tipo;
        this.conectable = conectable;
        }
        //Getter del identificador id
    public String getId() {
        return id;
    }

    //SETTER Y GETTER DE "TIPO"
    public void setTipo(String tipo){
    this.tipo = tipo;
    }
    public String getTipo(){
        return tipo;
    }

    public void setConectable(boolean conectables){
        this.conectable = conectable;
    }
    public boolean isConectable() {
        return conectable;
    }
    /*Metodo abstracto que se puede sobreescribir en la clase heredada de esta clase
        */
    public abstract void patronMovimiento();

}
