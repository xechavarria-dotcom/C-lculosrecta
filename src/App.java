import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Programa para realizar cálculos de la ecuación lineal");
    
    //Declarar objeto para leer datos por consola
    Scanner lector = new Scanner(System.in);

    //Leer las coordenadas del primer punto
    System.out.println("coordenadas del primer punto");
    System.out.print("X?");
    double X1=lector.nextDouble();
    System.out.print("Y?");
    double Y1=lector.nextDouble();

    System.out.println("coordenadas del segundo punto");
    System.out.print("X?");
    double X2=lector.nextDouble();
    System.out.print("Y?");
    double Y2=lector.nextDouble();

    //Proceso
    double distancia=Math.sqrt(Math.pow(X2 - X1, 2)+ (Math.pow(Y2 - Y1, 2)));

    //Salida
    System.out.println("La distancia entre los puntos es: "+ distancia);
}

}
