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
        System.out.println("Indique el cuil: ");
        String cuil = entrada.nextLine();
        System.out.println("Indique primer deposito en pesos: ");
        Double depositoPesos = entrada.nextDouble();
        System.out.println("Indique primer deposito en dolares: ");
        Double depositoDolares = entrada.nextDouble();
        
        //Instancia de la clase cuenta
        
        Cuenta miCuenta = new Cuenta();
        
        //Utilizar los metodos setters 
        miCuenta.establecerNombre(elNombre);
        miCuenta.establecerDni(dni);
        miCuenta.establecerCuil(cuil);
        miCuenta.depositaPesos(depositoPesos);
        miCuenta.depositaDolares(depositoDolares);
        
        //Utilizacion del metodo que devuelve los datos cargados
        miCuenta.mostrarDatos();
        
    }
    
}