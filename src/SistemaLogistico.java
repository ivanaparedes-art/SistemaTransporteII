import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
/**Clase encargada de gestionar la lista de vehiculos.
 * Aqui se implementan las operaciones CRUD y el uso de lambda y streams
 *
 * @author Ivana Paredes
 * @since 04/2026  05/2026
 */

public class SistemaLogistico {

    private List<Vehiculo> vehiculos = new ArrayList<>();

    public void crearVehiculo(Vehiculo v){
        vehiculos.add(v);
    }
    public void listarVehiculos(){
        vehiculos.forEach(System.out::println);
    }
    public Vehiculo buscarVehiculo(String id){
        for(Vehiculo v : vehiculos){
            if(v.getId().equals(id)){
                return v;
            }
        }
        return null;
    }
    public void modificarVehiculo(String id, String nuevoTipo, boolean nuevoConectable){
        Vehiculo v = buscarVehiculo(id);
        if(v != null){
            v.setTipo(nuevoTipo);
            v.setConectable(nuevoConectable);
            System.out.println("Vehiculo modificado correctamente.");
        }else{
            System.out.println("Vehiculo no encontrado.");
        }
    }
    public void eliminarVehiculo(String id){
        vehiculos.removeIf(v -> v.getId().equals(id));
    }

    /**
     * Aqui empieza la implementacion de stream
     */
    public void filtrarConectables(){
        vehiculos.stream().filter(Vehiculo::isConectable).forEach(System.out::println);
    }
    public void obtenerIds(){
        List<String> ids = vehiculos.stream().map(Vehiculo::getId).collect(Collectors.toList());
        System.out.println(ids);
    }
    public void contarVehiculos(){
        long cantidad = vehiculos.stream().count();
        System.out.println("Cantidad: "+ cantidad);
    }
    public void buscarPorTipo(String tipo){
        vehiculos.stream().filter(v -> v.getTipo().equalsIgnoreCase(tipo)).forEach(System.out::println);
    }
    /*
    PARA MEJORAR LA PROPUESTA
     */
    public void reporteConectable(){
        long cantidad = vehiculos.stream().filter(Vehiculo :: isConectable).count();
        System.out.println("Cantidad de vehiculos conectables: " + cantidad);
    }
    public void estadisticaPorTipo(String tipo){
        long cantidad = vehiculos.stream().filter(v -> v.getTipo().equalsIgnoreCase(tipo)).count();
        System.out.println("Cantidad de vehiculos" + tipo + ": " + cantidad);
    }
}
