package pruebacuenta;

/**
 *
 * @author Gregory Rodriguez
 */
public class Cuenta {
    //Estas son variables de instancia (Atributos o caracteristicas que deben tener una cuenta de banco)
    private String nombre;
    private String dni;
    private String cuil;
    private Double cuentaPesos = 0.0;
    private Double cuentaDolares = 0.0;
    
    /*Constructores 2 constructores, uno vacio para instanciar y utilizar solo con metodos y un constructor cargados con las variables
    public Cuenta(){
        
    }
    
    public Cuenta(String nombre, String dni, String cuil, Double cuentaPesos, Double cuentaDolares){
        this.nombre = nombre;
        this.dni = dni;
        this.cuil = cuil;
        this.cuentaPesos = cuentaPesos;
        this.cuentaDolares = cuentaDolares;
    }*/
    
    //Estos son metodos getters y setters(comportamientos que puede tener una cuenta de banco)
       
    public void establecerNombre(String nombre){
        this.nombre = nombre;
    }
    public String obtenerNombre(){
        return nombre;
    }
    
    public void establecerDni(String dni){
        this.dni = dni;
    }
    
    public String obtenerDni(){
        return dni;
    }
    
    public void establecerCuil(String cuil){
        this.cuil = cuil;
    }
    
    public String obtenerCuil(){
        return cuil;
    }
    
    public void depositaPesos(Double pesos){
        this.cuentaPesos += pesos;
    }
    
    public Double obtenerPesos(){
 
        return cuentaPesos;
    }
    
    public void retirarPesos(Double pesos){
        if (this.cuentaPesos >= pesos){
            this.cuentaPesos -= pesos;
        }
        else{
            System.out.println("Cantidad no autorizada");
        }
    }
        
    public void depositaDolares(Double dolares){
        this.cuentaDolares += dolares;
    }
    
    public Double obtenerDolares(){
 
        return cuentaDolares;
    }
    
    public void retirarDolares(Double dolares){
        if (this.cuentaDolares >= dolares){
            this.cuentaDolares -= dolares;
        }
        else{
            System.out.println("Cantidad no autorizada");
        }
     
    }
    
    public void mostrarDatos(){
        limpiarConsola();
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Dni: "+this.dni);
        System.out.println("Cuil: "+this.cuil);
        System.out.println("Saldo pesos: AR$ "+this.cuentaPesos);
        System.out.println("Saldo dolares: U$D "+this.cuentaDolares);
    }
    

    public void limpiarConsola() {
        // Imprime 50 líneas en blanco para desplazar el texto viejo hacia arriba
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

}
