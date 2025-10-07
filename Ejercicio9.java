import java.util.Scanner;
public class Ejercicio9 {

public static void main(String[] args) {
    char caracter;
String  resultado ;

// creo  un objet escanner 
Scanner scanner =new Scanner(System.in);


// solicite un caractere 
System.out.println(" Solicite un carater ");
caracter=scanner.nextLine().charAt(0);



resultado =(Character.isUpperCase(caracter )) ?" caracter Mayúscula ":" caracter Minúscula ";

System.out.println(resultado);







}
    
}
