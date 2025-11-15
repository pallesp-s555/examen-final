/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenfinal2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Jorge
 */
public class Examenfinal2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Restaurante restaurante=new Restaurante(5,"hamburguesa,pizza,helado",3,35,105);
        
        
        System.out.println("1.Codigo:"+restaurante.getCodigo());
        System.out.println("2.Alimento:"+restaurante.getAlimento());
        System.out.println("3.Cantidad:"+restaurante.getCantidad());
        System.out.println("4.Precio:"+restaurante.getPrecio());
        System.out.println("5.Total:"+restaurante.getTotal());
        List<Restaurante> listaRestaurante = new ArrayList<>();
        
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese código:");
        int codigo = lector.nextInt();
        lector.nextLine();

        System.out.println("Ingrese nombre del alimento:");
        String alimento = lector.nextLine();

        System.out.println("Ingrese cantidad:");
        int cantidad = lector.nextInt();

        System.out.println("Ingrese precio:");
        double precio = lector.nextDouble();

        double total = cantidad * precio;

        System.out.println("Total calculado: " + total);

        Restaurante nuevo = new Restaurante(codigo, alimento, cantidad, precio, total);
        listaRestaurante.add(nuevo);

        System.out.println("\nRegistro añadido correctamente:");
        System.out.println("Código: " + nuevo.getCodigo());
        System.out.println("Alimento: " + nuevo.getAlimento());
        System.out.println("Cantidad: " + nuevo.getCantidad());
        System.out.println("Precio: " + nuevo.getPrecio());
        System.out.println("Total: " + nuevo.getTotal());
    } 
       
    }

