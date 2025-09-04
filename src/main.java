import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        var Scanner = new Scanner (System.in);
        System.out.println("informe o primeiro número:");
        var value1 = Scanner . nextInt();
        System.out.printf("a raíz quadrada de %s é %s \n" , value1, Math.sqrt(value1));
        
    }
}
