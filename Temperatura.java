import java.util.Scanner;

public class Temperatura {
  
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em Celsius: ");
        float celsius = sc.nextFloat();

        if (celsius > 30)  {
            System.out.println("Está elevada.");
        } else if (celsius <= 30) {
            System.out.println("Está normal.");
        } 

        sc.close();
    }
}