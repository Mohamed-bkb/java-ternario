import java.util.Scanner ;
public class Ejercicio8 {


    public static void main(String[] args) {
        
int num1 ;
String resultado;


        Scanner scanner =new Scanner(System.in);
System.out.println(" INGRESER EL NUMERO ");
num1 =scanner.nextInt();

resultado = ((num1>=9)&&(num1<10))?"Ha obtenido una A"
: (num1>=8)&&(num1<9)?"Ha obtenido una B"
: (num1>=7)&&(num1<8)?"Ha obtenido una C"
: (num1>=6)&&(num1<7)?"Ha obtenido una D"
: (num1<6)&&(num1>=0)?"Ha obtenido una F":"Introduzca un valor correcto";


System.out.println(resultado);


    }
    
}
