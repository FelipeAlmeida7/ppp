/*
 Aqui estou garantindo no padrao Singleton que estou instanciando apenas uma vez as fabricas de carros
Evitando a criação de objetos duplicados para representar o mesmo fabricante
 */

public class Singleton {

    private static IVehicleMaker toyota;

    private static IVehicleMaker honda;

    private Singleton() {}

    public static IVehicleMaker getToyota(){
        if(toyota == null) {
            toyota = new FabricaToyota();
        }
        return toyota;
    }

    public static IVehicleMaker getHonda() {
        if(honda == null) {
            honda = new FabricaHonda();
        }
        return honda;
    }
}