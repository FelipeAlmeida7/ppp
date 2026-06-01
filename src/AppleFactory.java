public class AppleFactory implements FabricanteCelular{

    @Override
    public Celular constroiCelular(String modelo){

        if(modelo.equals("IPhone17")){
            return new Iphone17();
        } else {
            return new Iphone13();
        }
    }
    }


