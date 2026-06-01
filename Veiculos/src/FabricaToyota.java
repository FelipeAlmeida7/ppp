/*
aqui faço com que o cliente nao precise ter conhecimento sobre as minhas classes
encapsula a lógica de criação dos veículos

 */

public class FabricaToyota implements IVehicleMaker {

    @Override
    public IVehicle makeVehicle(String modelo) {

        switch (modelo) {
            case "Corolla":
                return new Corolla();

            case "Hilux":
                return new Hilux();

            case "Etios":
                return new Etios();

            default:
                return null;
        }
    }
}