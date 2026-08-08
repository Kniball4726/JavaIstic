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
    
    //Estos son metodos (comportamientos que puede tener una cuenta de banco)
       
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
    

}
