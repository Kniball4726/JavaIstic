/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebacuenta;

import java.util.Scanner;

/**
 *
 * @author glrd4
 */
public class PruebaCuenta {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        
        Cuenta miCuenta = new Cuenta();
        
        System.out.println("El nombre inicial es:\n"+miCuenta.obtenerNombre());
        System.out.println("Introduce el nombre: ");
        String elNombre = entrada.nextLine();
        miCuenta.establecerNombre(elNombre);
        System.out.println("");
        System.out.println("El nombre del objeto miCuenta: "+miCuenta.obtenerNombre());
    }
    
}
