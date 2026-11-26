/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package listadoble;

/**
 *
 * @author erika
 */
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        listaDoble lista = new listaDoble();
        int op;

        do {
            System.out.println("\nLista Doblemente Enlazada:");
            System.out.println("  [1] Agregar numero de manera ordenada");
            System.out.println("  [2] Agregar numero en un indice");
            System.out.println("  [3] Borrar numero por su valor");
            System.out.println("  [4] Borrar numero por su indice");
            System.out.println("  [5] Borrar el ultimo numero de la lista");
            System.out.println("  [6] Ver la lista");
            System.out.println("  [7] Terminar");
            System.out.print("Elige una opcion > ");
            op = sc.nextInt();

            if (op == 1) {
                System.out.print("Numero a agregar > ");
                int n = sc.nextInt();
                lista.insertarOrdenado(n);
                System.out.println("Se agrego el " + n + " en su lugar.");

            } else if (op == 2) {
                System.out.print("Indice > ");
                int indice = sc.nextInt();
                System.out.print("Numero > ");
                int n = sc.nextInt();
                if (lista.insertarEnPosicion(indice, n)) {
                    System.out.println("Se agrego el " + n + " en el indice " + indice + ".");
                }

            } else if (op == 3) {
                System.out.print("Numero a borrar > ");
                int n = sc.nextInt();
                boolean borrado = lista.eliminarPorValor(n);
                System.out.println(borrado ? "Se borro el " + n + "." : "El " + n + " no esta en la lista.");

            } else if (op == 4) {
                System.out.print("Indice a borrar > ");
                int indice = sc.nextInt();
                try {
                    int n = lista.eliminarEnPosicion(indice);
                    System.out.println("Se borro el " + n + " del indice " + indice + ".");
                } catch (IllegalStateException e) {
                    System.out.println("No se pudo: " + e.getMessage());
                }

            } else if (op == 5) {
                boolean borrado = lista.eliminarUltimo();
                System.out.println(borrado ? "Se borro el ultimo numero." : "No hay nada que borrar.");

            } else if (op == 7) {
                System.out.println("Adios.");

            } else if (op != 6) {
                System.out.println("opcion no valida");
            }

            
            if (op != 7) {
                System.out.println("Inicio -> Fin : " + lista);
                System.out.println("Fin -> Inicio : " + lista.mostrarReversa());
                System.out.println("Elementos     : " + lista.getTamanio());
            }

        } while (op != 7);

        sc.close();
    }
}
