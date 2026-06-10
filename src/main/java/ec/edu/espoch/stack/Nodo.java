/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.stack;

public class Nodo {

    int dato;//Variable que almacenará un valor entero
    Nodo siguiente;// Referencia al siguiente nodo en la estructura

    //constructor que recibe un entero como dato
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
    //metodo para obtener el dato
    public int getDato(){
        return dato;
    }


}
