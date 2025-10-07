import java.util.Scanner;

public class EJERCICIO2 {

    public static void main(String[] args) {
        
int num1 , num2 , num3 ,menor;

// crea objeto Escanner
Scanner scanner = new Scanner(System.in);

// solicite 3 numeros 

System.out.println(" Intrudoce primero numero ");
num1 =scanner.nextInt();
    
System.out.println("Introduce segundo numero ");
num2=scanner.nextInt();

System.out.println("Intrudoce tricero numero ");
num3 =scanner.nextInt();


  menor = (num1 < num2)? (num1 < num3 ? num1 : num3) : (num2 < num3 ? num2 : num3);


 

  

//Imprime la salida 
        System.out.println(menor);
       
// cierra el escaner 
scanner.close();




}
    
}
