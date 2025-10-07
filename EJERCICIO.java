
import java.util.Scanner;
public class EJERCICIO {

    
    public static void main(String[] args) {
        

int numEntrada ;
String resultado ;

//crea objeto escaner

Scanner miEntrada =new Scanner(System.in);

//Solicita la edad al usuario con Scanner 
        System.out.println("Solicite un numero entero  ");
        numEntrada= miEntrada.nextInt();

       
        resultado= numEntrada > 0 ?"El numero es positivo ":numEntrada ==0?"El numero es cero ":"El numero es negativo";

        //Imprime la salida 
        System.out.println(resultado);
       
// cierra el escaner 
miEntrada.close();
    }
}