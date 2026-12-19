
import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author natal
 */
public class MaquinaExpendedora {
    private String[][] nombreGolosina;
    private int[][] cantidad;
    private double[][] precio;
    private double ventas;
    
    
    public MaquinaExpendedora() {
        
    }
    
     public MaquinaExpendedora(String[][] nombreGolosina,int[][] cantidad, double[][] precio, double ventas) {
        this.nombreGolosina=nombreGolosina;
        this.cantidad=cantidad;
        this.precio=precio;
        this.ventas+=ventas;
    }
     
     
      public static void inicializarMaquina(int[][] cantidad) {
        for (int i = 0; i < cantidad.length; i++) {
            for (int j = 0; j < cantidad[0].length; j++) {
                cantidad[i][j] = 5;
            }
        }
    }
         
      

     public double pedirGolosina(Scanner entrada, String[][] nombreGolosina, int[][] cantidad, double ventas, double[][] precio) {
         System.out.println("Introduce la posición de la golosina que deseas (fila, columna): ");
        //ventas=0;
        try {
            int fila = entrada.nextInt();
            int columna = entrada.nextInt();
            if (fila >= 0 && fila < nombreGolosina.length && columna >= 0 && columna < nombreGolosina[0].length) {
                if (cantidad[fila][columna] > 0) {
                    cantidad[fila][columna]--;
                    System.out.println("Has seleccionado " + nombreGolosina[fila][columna] + nombreGolosina[fila][columna].length()+ ". Quedan " + cantidad[fila][columna] + " unidades.");
                    getventas(precio, ventas, fila, columna);
                } else {
                    System.out.println("No quedan golosinas en esa posición.");
                    ventas+=precio[fila][columna];
                }
            }

        } catch (InputMismatchException ex) {
            System.out.println("No ha introducido un valor válido.");
        }
        return ventas;
    }
     
     
     
     
     
     public void mostrarGolosinas(String nombreGolosina[][], double[][] precio) {
        for (int i = 0; i < nombreGolosina.length; i++) {
            for (int j = 0; j < nombreGolosina[0].length; j++) {
                System.out.println("Golosina: " + nombreGolosina[i][j] + " - Precio: " + precio[i][j]);
            }
            System.out.println("");
        }
    }

     
    public void rellenarGolosinas(Scanner entrada, String nombreGolosina[][], int cantidad[][]) {
        System.out.println("Introduce la contraseña: ");
        try {
            String contraseña = entrada.next();
            if (contraseña.equals("Golosina")) {
                System.out.println("Introduce la posición de la golosina que deseas rellenar: ");
                int fila = entrada.nextInt();
                int columna = entrada.nextInt();
                if (fila >= 0 && fila < nombreGolosina.length && columna >= 0 && columna < nombreGolosina[0].length) {
                    cantidad[fila][columna] = cantidad[fila][columna]++;
                    System.out.println("Se ha rellenado la golosina " + nombreGolosina[fila][columna] +nombreGolosina[fila][columna].length()+ ". Ahora hay " + cantidad[fila][columna] + " unidades.");
                    System.out.println("");
                } else {
                    System.out.println("Posición no válida.");
                    System.out.println("");
                }
            } else {
                System.out.println("Contraseña incorrecta.");
                System.out.println("");
            }
        } catch (InputMismatchException ex) {
            System.out.println("No ha introducido un valor válido.");
        }
    }  

    
    public static double getventas(double [][] precio, double ventas, int fila, int columna) {
        ventas+=precio[fila][columna];
           return ventas;
    }
      
}
