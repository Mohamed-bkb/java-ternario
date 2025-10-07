import java .util.Scanner;

public class EJERCICIO3{



   public static void main(String[] args) {
int Temp ;
String resultado ;

Scanner scanner =new Scanner(System.in);

System.out.println(" Pida  temperatura en grados Celsius.");

Temp=scanner.nextInt();


resultado = Temp >=30? "Hace calor" : "Hace frío";




   }




}