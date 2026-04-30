/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exament1;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author UCC20335
 */
public class ExamenT1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);
        ArrayList<Trabajador> lista = new ArrayList<>();

        int opcion = 0;

        do {
            try {
                System.out.println("\n=== MENU ===");
                System.out.println("1. Agregar trabajador");
                System.out.println("2. Listar trabajadores");
                System.out.println("3. Salir");
                System.out.print("Opcion: ");
                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();

                        System.out.print("Tipo Documento (DNI/CE): ");
                        String tipoDoc = sc.nextLine();

                        System.out.print("Numero Documento: ");
                        String numDoc = sc.nextLine();

                        System.out.print("Regimen (728/LOCACION): ");
                        String regimen = sc.nextLine();

                        System.out.print("Pension (INTEGRA/PRIMA/HABITAT/ONP): ");
                        String pension = sc.nextLine();

                        System.out.print("Sueldo: ");
                        double sueldo = sc.nextDouble();

                        System.out.print("Tiene hijos (true/false): ");
                        boolean hijos = sc.nextBoolean();

                        System.out.print("Trabaja de noche (true/false): ");
                        boolean noche = sc.nextBoolean();

                        Trabajador t = new Trabajador(id, nombre, tipoDoc, numDoc,
                                regimen, pension, sueldo, hijos, noche);

                        lista.add(t);
                        System.out.println("Trabajador agregado correctamente.");
                        break;

                    case 2:
                         System.out.println("\n=== LISTA ===");
                         for (int i = 0; i < lista.size(); i++) {
                             System.out.println(lista.get(i));
                         }break;
                    case 3:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion invalida");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error en datos ingresados");
                sc.nextLine(); 
                opcion = 0;
            }

        } while (opcion != 3);

        sc.close();    
    }   
}
