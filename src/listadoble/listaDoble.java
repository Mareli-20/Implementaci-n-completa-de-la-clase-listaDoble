/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listadoble;

/**
 *
 * @author erika
 */
public class listaDoble {
    public int tamanio;
    public Nodo cabeza;
    public Nodo cola;
    
    public listaDoble(){
        tamanio=0;
        cabeza=null;
        cola=null;
    }
    
    //revisa si la lista esta vacia 
    public boolean estaVacia(){
        if(cabeza==null && cola==null){
            return true;
        }else{
            return false;
        }
    }
    
    //obtiene el tamaño de la lista 
    public int getTamanio(){
        return tamanio;
        
    }
    
    //busca un valor en especifico dentro de la lista 
    public boolean Buscar(int x){ 
        if(estaVacia()) //Primero revisa si esta vacia, de ser asi retorna falso
            return false; 
        
        Nodo actual=cabeza; //Se crea una variable llamada actual
        
        while(actual.getSiguiente()!=null){ //Recorre la lista hasta que el siguiente de actual sea null
            if(actual.getDato()==x){ //Si encuentra el valor devuelve true 
                return true;
            }
            actual=actual.getSiguiente();  
        }
        return false;//Sino lo encuentra retorna falso
    }
    
    //Obtiene un nodo
    public Nodo obtenerNodo(int pos){
        if(pos <=0 || pos>tamanio){ //Compara si la posicion a obtener esta dentro del rango del tamaño 
            throw new IllegalStateException("posición invalida: "+pos+ "Rango valido es de 1 a "+tamanio);
        }
        Nodo actual=cabeza; //Se crea una variable llamada actual
        for(int i =0;i<pos;i++){ 
            actual=actual.getSiguiente();
        }
        return actual; // Devuelve el nodo que quedó en la posición solicitada
    }
    
    //Actualiza el dato del nodo en la posición indicada
    public void actualizar(int dato, int pos){
        Nodo actual=obtenerNodo(pos); // Obtiene el nodo de la posición pos
        actual.setDato(dato);  // Cambia su dato por el nuevo valor
    }
    
    //Imprime la lista de la cabeza a la cola
    @Override
    public String toString(){
        String res="null <-";
        Nodo actual=cabeza;
        while(actual.getSiguiente()!=null){
            res=res+"<-["+actual.getDato()+"]->";
            actual=actual.getSiguiente();
        }
        res=res+"null";
        return res;
    }
    
    // Imprime la lista desde la cola hasta la cabeza
    public String mostrarReversa() {
        String res = "null <- ";
        Nodo actual = cola;
        while (actual != null) {
            res = res + "[" + actual.getDato() + "] ";
            actual = actual.getAnterior();
        }
        return res + "-> null";
    }
    
    //inserta un valor al inicio de la lista 
    public void insertarAlInicio(int dato){
        Nodo nuevo=new Nodo(dato);
        if (estaVacia()){ 
            cabeza=nuevo;
            cola=nuevo;
            tamanio++;
        }else{
            nuevo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevo);
            cabeza=nuevo;
            tamanio++;
        }
    }
    
    //Elimina el valor inicial de la lista 
    public int eliminarAlInicio(){
        if(estaVacia()){ //Primero evalua si esta vacia 
            throw new IllegalStateException("La lista está vacia");
        }
        int dato=cabeza.getDato();
        cabeza=cabeza.getSiguiente();
        cabeza.getAnterior().setSiguiente(null);
        cabeza.setAnterior(null);
        tamanio--;  //Le resta 1 al tamaño de la lista 
        return dato;
    }
    
    // Inserta dato en la posición pos (empezando en 0)
public boolean insertarEnPosicion(int pos, int dato) {

    // Valida el rango
   if(pos<=0 || pos>tamanio){
            throw new IllegalStateException("posicion invalida"+ pos + "rango valido es de 1 a"+tamanio);
        }

    Nodo nuevo = new Nodo(dato);

    // lista vacía: el nuevo es cabeza y cola a la vez
    if (estaVacia()) {
        cabeza = nuevo;
        cola = nuevo;
    }
    // Inserta al inicio
    else if (pos == 0) {
        nuevo.siguiente = cabeza;  
        cabeza.anterior = nuevo;    
        cabeza = nuevo;             
    }
    // insertar al final
    else if (pos == tamanio) {
        nuevo.anterior = cola;      
        cola.siguiente = nuevo;     
        cola = nuevo;              
    }
    // insertar en medio
    else {
        // Avanzar hasta el nodo que está en la posición 'pos'
        Nodo actual = cabeza;
        for (int i = 0; i < pos; i++) {
            actual = actual.siguiente;
        }
        Nodo previo = actual.anterior;  // el que queda antes del nuevo

        // Reconectar los 4 enlaces:  previo <-> nuevo <-> actual
        nuevo.anterior = previo;
        nuevo.siguiente = actual;
        previo.siguiente = nuevo;
        actual.anterior = nuevo;
    }

    tamanio++;
    return true;
}
    
    //Elimina dependiendo del valor deseado
    public boolean eliminarPorValor(int dato){
        if(estaVacia())
            return false;
        Nodo actual=cabeza;  
        while (actual!=null){  // mientras no sea diferente de nulo va a seguir
            if(actual.getDato()==dato){  // en el avance se busca el dato y si es igual lo elimina
                if (actual== cabeza && actual == cola) { //si el actual es igual a cabeza y el auz es igual a cola entonces
                    cabeza = null;
                    cola = null;
                }
                else if(actual==cabeza){ //Si el actual es igual a la cabeza
                    cabeza = actual.getSiguiente();
                    cabeza.setAnterior(null);
                }
                else if(actual == cola){ //Si el actual es igual a la cola
                    cola= actual.getAnterior();
                    cola.setSiguiente(null);

                }
                else {//para saltar el dato
                    actual.getAnterior().setSiguiente(actual.getSiguiente());
                    actual.getSiguiente().setAnterior(actual.getAnterior());

                }

                tamanio--; //Resta uno al tamaño de la lista 
                return true;
            }
            actual=actual.getSiguiente();
        }
        return false;
    }
    
    
    //inserta un nuevo dato manteniendo la lista ordenada 
    public boolean insertarOrdenado(int dato){
         Nodo nuevo = new Nodo(dato);
         if (estaVacia()){ //Si esta vacia entonces 
             cabeza= nuevo;
             cola= nuevo;
         }
         else if (dato <= cabeza.getDato()){ //Si el dato es menor que el dato de la cabeza 
             nuevo.setSiguiente(cabeza);
             cabeza.setAnterior(nuevo);
             cabeza=nuevo;
         } else if (dato >=cola.getDato()) { //Si el dato es mayor que el dato de la cola 
             nuevo.setAnterior(cola);
             cola.setSiguiente(nuevo);
             cola=nuevo;
         }
         else {
             Nodo actual = cabeza; 
             while (actual.getDato() < dato){
                actual= actual.getSiguiente();
             }
             Nodo previo = actual.getAnterior();

             nuevo.setAnterior(previo);
             nuevo.setSiguiente(actual);
             previo.setSiguiente(nuevo);
             actual.setAnterior(nuevo);
         }
         tamanio++;
         return true;
    }
    
    // Elimina el último nodo de la lista
    public boolean eliminarUltimo() {
        if (estaVacia()) { //Si esta vacia entonces 
            return  false;
        }
        if (cabeza == cola) {
            cabeza = null;
            cola = null;
        } else {
            cola = cola.getAnterior();  
            cola.getSiguiente().setAnterior(null);
            cola.setSiguiente(null);
        }
        tamanio--;
        return true;
    }
    
    // Elimina el nodo en la posición indicada (base 0) y devuelve su dato
    public int eliminarEnPosicion(int pos){
        if (pos<0 || pos>= tamanio){
            throw new IllegalStateException("posicion invalida " + pos);
        }

        //recorrer y llegar al nodo a eliminar
        Nodo actual=cabeza;
        for (int i=0; i<pos; i++){
            actual=actual.getSiguiente();
        }
        int dato = actual.getDato(); 
        if (actual == cabeza && actual == cola) {
            cabeza = null;
            cola = null;
        }
        else if (actual == cabeza) {
            cabeza = actual.getSiguiente();
            cabeza.setAnterior(null);
        }
        else if (actual == cola) {
            cola = actual.getAnterior();
            cola.setSiguiente(null);
        }
        else {
            actual.getAnterior().setSiguiente(actual.getSiguiente());
            actual.getSiguiente().setAnterior(actual.getAnterior());
        }
        tamanio--;
        return dato;
    }
    
    
}