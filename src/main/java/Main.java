import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        calcularArea();
    }

    public static void calcularArea(){
        Scanner baseTriangulo = new Scanner(System.in);
        Scanner alturaTriangulo = new Scanner(System.in);
        double base;
        double altura;
        System.out.print("Digite a base do triângulo em centímetros: ");
        base = baseTriangulo.nextDouble();
        System.out.print("Digite a altura do triângulo em centímetros: ");
        altura = alturaTriangulo.nextDouble();
        double area = (base * altura) / 2;
        System.out.printf("A área do triângulo é de %.2fcm²", area);
    }
}
