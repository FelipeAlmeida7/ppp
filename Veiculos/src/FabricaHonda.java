/*
aqui faço com que o cliente nao precise ter conhecimento sobre as minhas classes
encapsula a lógica de criação dos veículos


 */

public class FabricaHonda implements IVehicleMaker {
    @Override
    public IVehicle makeVehicle(String modelo) {

        switch (modelo) {
            case "Civic":
                return new Civic();

            case "City":
                return new City();

            case "Fit":
                return new Fit();

            default:
                return null;
        }
    }
}