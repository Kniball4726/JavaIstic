package pruebacuenta;

import java.util.Scanner;

public class PruebaCuenta {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce el nombre: ");
        String elNombre = entrada.nextLine();
        System.out.println("Introduce el dni: ");
        String dni = entrada.nextLine();
        System.out.println("Indique el cuil");
        String cuil = entrada.nextLine();
        System.out.println("Indique primer deposito en pesos: ");
        Double depositoPesos = entrada.nextDouble();
        System.out.println("Indique primer deposito en dolares: ");
        Double depositoDolares = entrada.nextDouble();
        
        Cuenta miCuenta = new Cuenta(elNombre,dni,cuil,depositoPesos,depositoDolares);
        
        miCuenta.mostrarDatos();
    }
    
}