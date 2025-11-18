/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package raymundoquintanilla_17112025;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here 
        
        ArbolTernarioRecursivo arbol = new ArbolTernarioRecursivo(13);
        arbol.insertar('A');//INDICE CERO Ó RAIZ
        arbol.insertar('B');//
        arbol.insertar('C');//
        arbol.insertar('D');//
        arbol.asignarHijos(0, 1, 2, 3);
        arbol.insertar('E');//
        arbol.insertar('F');//
        arbol.insertar('G');//
        arbol.asignarHijos(1, 4, 5, 6);
        arbol.insertar('H');//
        arbol.insertar('I');//
        arbol.insertar('J');//
        arbol.asignarHijos(2, 7, 8, 9);
        arbol.insertar('K');//
        arbol.insertar('L');//
        arbol.insertar('M');//
        arbol.asignarHijos(3, 10, 11, 12);
        //arbol.insertar('N');
        
        System.out.println("recorrido preorden");
        System.out.println("-------------------");
        arbol.recorrerPreOrden(arbol.raiz);
        //System.out.println();
        
        System.out.println("recorrido in orden");
        System.out.println("-------------------");
        arbol.recorrerInOrden(arbol.raiz);
        //System.out.println();
        
        System.out.println("recorrido post orden");
        System.out.println("-------------------");
        arbol.recorrerPostOrden(arbol.raiz);
        //System.out.println();
    }    
}
