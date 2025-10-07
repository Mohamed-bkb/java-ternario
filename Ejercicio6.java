import java.util.Scanner;

public class Ejercicio6 {


public static void main(String[] args) {

    Scanner scanner =new Scanner(System.in);


    int num ;
    String resultado ;

    System.out.println("Ingrese el numero ");
    num =scanner.nextInt();

resultado = ( num > 100 && num < 200 )  || (num >300 && num < 350)?" iclusive":"Fuera del rango";



System.out.println(resultado);


}




    
}
