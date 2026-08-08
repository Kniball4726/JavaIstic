package pruebacuenta;

import java.util.Scanner;

public class PruebaCuenta {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        
        Cuenta miCuenta = new Cuenta();
        
        System.out.println("Introduce el nombre: ");
        String elNombre = entrada.nextLine();
        System.out.println("Introduce el dni: ");
        String dni = entrada.nextLine();
        System.out.println("Indique monto a depositar: ");
        Double deposito = entrada.nextDouble();
        
        miCuenta.depositaPesos(deposito);
        
        System.out.println("Tu saldo actuales: "+miCuenta.obtenerPesos());
        
        System.out.println("Indique monto a retirar: ");
        Double retiro = entrada.nextDouble();
        
        miCuenta.retirarPesos(retiro);
        
        System.out.println("Tu saldo actual es: "+miCuenta.obtenerPesos());
        
        
    }
    
}