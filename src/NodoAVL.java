public class NodoAVL {
    Paquete dato;
    NodoAVL izquierdo;
    NodoAVL derecho;
    int altura;

    public NodoAVL(Paquete dato) {
        this.dato = dato;
        this.altura = 1;
    }
}
