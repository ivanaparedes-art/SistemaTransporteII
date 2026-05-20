/**
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 */

public class Main {
    public void main(String[] args) {

        /**
         * Este es el codigo anterior(Practica 1)
         */
        CentroControl centroControl = new CentroControl();

        Vehiculo dron = new DronTransporte("D1", "Camion", true);
        Vehiculo camion = new CamionAutonomo("C1", "Auto", false);

        centroControl.registrarUnidad(dron);
        centroControl.registrarUnidad(camion);

        centroControl.monitorearFlota();

        /**
         * Este es el nuevo codigo (Practica 2)
         */
        SistemaLogistico sistemaLogistico = new SistemaLogistico();

        sistemaLogistico.crearVehiculo(camion);
        sistemaLogistico.crearVehiculo(dron);

        sistemaLogistico.buscarVehiculo("D1");

        System.out.println("\nModificar vehiculo: ");
        sistemaLogistico.modificarVehiculo("D1", "Camion pesado", false);

        System.out.println("\nLista: ");
        sistemaLogistico.listarVehiculos();

       sistemaLogistico.eliminarVehiculo("D1");

        System.out.println("\nFiltrar conectables: ");
        sistemaLogistico.filtrarConectables();

        System.out.println("\nBuscar por tipo:");
        sistemaLogistico.buscarPorTipo("Auto");

        sistemaLogistico.obtenerIds();
        sistemaLogistico.contarVehiculos();

        System.out.println("\nReporte; ");
        sistemaLogistico.reporteConectable();

        System.out.println("\nEstadistica: ");
        sistemaLogistico.estadisticaPorTipo("Camion");

    }

}