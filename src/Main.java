import java.util.Scanner;

class Main{

    static void main(String args[]){
        Scanner sc = new Scanner(System.in);



        FabricanteCelular apple = FabricanteCelularSingleton.getAppleInstance();
        FabricanteCelular samsung = FabricanteCelularSingleton.getSamsungInstance();

        Celular iphone13 = apple.constroiCelular("IPhone13");
        iphone13.fazLigacao();
        iphone13.tiraFoto();

        Celular galaxyJ7 = samsung.constroiCelular("Galaxy8");
        galaxyJ7.fazLigacao();
        galaxyJ7.tiraFoto();

        Celular iphone17 = apple.constroiCelular("IPhone17");
        iphone17.fazLigacao();
        iphone17.tiraFoto();
    }
}