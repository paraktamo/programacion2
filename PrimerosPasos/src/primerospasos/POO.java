package primerospasos;

//import java.util.Scanner;

public class POO {
    public static void main(String[] args){
        
        Alumno alu1 = new Alumno();
        Alumno alu2 = new Alumno(12, "Javier", "Luisina");
        
        System.out.println("El ID de Alummno 2 es: " + alu2.getAlumnoId());
        
        alu1.setAlumnoId(8);
        alu1.setAlumnoNombre("Luisina");
        alu1.setAlumnoApellido("Todocode");
        
        System.out.println(alu1);
        System.out.println(alu1.id);    
        System.out.println(alu1.nombre);    
        System.out.println(alu1.apellido);    
        
    }
     
   
}