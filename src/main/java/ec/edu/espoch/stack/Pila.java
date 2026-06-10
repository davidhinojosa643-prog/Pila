/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.stack;

public class Pila {

    private Nodo cima; //Representa la cima
    private int tamaño; //Almacena el tamaño de la pila

    public Pila() {
        this.cima = null;
        this.tamaño = 0;
    }
// Método para agregar un elemento en la pila (push)

    public void push(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.siguiente = cima;// El nuevo nodo apunta al anterior nodo de la cima
        cima = nuevoNodo; //La cima ahora es el nuevo nodo
        tamaño++;
    }
    
    
    //
    public int pop(){
        int dato = cima.getDato();
        cima = cima.siguiente;
        tamaño--;
        return dato;
    }
    
    public int peek(){
        return cima.getDato();
    }
    
    
    public boolean isEmpty(){
        return cima == null;
    }
    
    public int getTamaño(){
        return tamaño;
    }
    
    public void mostarElementos(){
        Nodo actual = cima;
        System.out.println("Elementos en la pila: ");
        while (actual != null){
            System.out.println(actual.getDato());
            actual = actual.siguiente;
        }
    }
    
    

}
