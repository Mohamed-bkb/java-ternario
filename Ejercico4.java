
import java .util.Scanner ;
public class Ejercico4 {


public static void main(String[] args) {


int num ;
String resuldato ;


Scanner scanner =new Scanner(System.in);

System.out.println(" Ingresar un numero ");
num=scanner.nextInt();

String resultado =num %2 ==0 || num% 5==0 ?" El numero es Par ":"El numero no es Par";


 System.out.println(resultado);    
}

    
}
