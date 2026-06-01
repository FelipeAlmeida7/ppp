import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     IVehicleMaker honda = Singleton.getHonda();
     IVehicleMaker toyota = Singleton.getToyota();
        IVehicle etios =toyota.makeVehicle("Hilux");
        etios.drive();
        honda.makeVehicle("Civic");
        honda.makeVehicle("City");
    }
}
