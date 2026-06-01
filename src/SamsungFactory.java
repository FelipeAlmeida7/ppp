public class SamsungFactory implements FabricanteCelular{
    @Override
    public Celular constroiCelular(String modelo) {
        if(modelo.equals("galaxyJ7")){
            return new galaxyJ7();
        } else {
            return new GranPrime();
        }
    }
}
