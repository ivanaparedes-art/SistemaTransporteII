/**
 * Interfaz de definicion de contratos "IConectable"
 * Contiene un metodo que permite sincronizarGPS con los vehiculos que necesiten
 *
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 *
 */

public interface IConectable {
    /*
    Metodo abstracto que se sobreescribira en todas las clases que
    *implementen IConectable
     */

    public abstract void sincrinizarGPS();
}
