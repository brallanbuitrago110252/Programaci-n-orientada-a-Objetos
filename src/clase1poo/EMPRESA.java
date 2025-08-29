package clase1poo;


public class EMPRESA {
    String nombre;
    int capital;
    
    public EMPRESA( String nombre, int capital){
        
        this.nombre = nombre;
        this.capital = capital;
    }
    
    public void registrarAumento(){
        System.out.println(" el aumento del capital de la empresa " + nombre +" fue de :" + capital);
    }
    
    
   
}
