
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
public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[][] nombreGolosina = {
            {"KitKat", "Chicles de fresa", "Lacasitos", "Palotes"},
            {"Kinder Bueno", "Bolsa variada Haribo", "Chetoos", "Twix"},
            {"Kinder Bueno", "M&M'S", "Papa Delta", "Chicles de menta"},
            {"Lacasitos", "Crunch", "Milkybar", "KitKat"}
        };
        double[][] precio = {
            {1.1, 0.8, 1.5, 0.9},
            {1.8, 1, 1.2, 1},
            {1.8, 1.3, 1.2, 0.8},
            {1.5, 1.1, 1.1, 1.1}
        };
        int[][] cantidad=new int[4][4];
        int opcion;
        double ventas=0;
        MaquinaExpendedora maquina = new MaquinaExpendedora(nombreGolosina, cantidad, precio, ventas);
        do {
            MaquinaExpendedora.inicializarMaquina(cantidad);
            System.out.println("------Bienvenido a mi máquina expendedora!!------");
            System.out.println("1. Pedir golosina");
            System.out.println("2. Mostrar golosinas");
            System.out.println("3. Rellenar golosinas");
            System.out.println("4. Apagar máquina");
            System.out.println("Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    ventas=maquina.pedirGolosina(entrada, nombreGolosina, cantidad, ventas, precio);
                    break;
                case 2:
                    maquina.mostrarGolosinas(nombreGolosina, precio);
                    break;
                case 3:
                    maquina.rellenarGolosinas(entrada, nombreGolosina, cantidad);
                    break;
                case 4:
                    System.out.println("Ventas totales: " +ventas+ "€");
                    break;
            }

        } while (opcion != 4);
    }
    
       
    
    
}
