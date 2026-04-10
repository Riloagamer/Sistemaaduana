public class ArbolBinarioBusqueda {
    private NodoABB raiz;

    public ResultadoOperacion insertar(Paquete paquete) {
        ResultadoOperacion resultado = new ResultadoOperacion();
        raiz = insertar(raiz, paquete, resultado);
        if (resultado.isInsertado()) {
            resultado.setMensaje("Paquete urgente agregado al patio de despacho.");
        } else if (resultado.isActualizado()) {
            resultado.setMensaje("El paquete urgente ya existia y se actualizo.");
        }
        return resultado;
    }

    private NodoABB insertar(NodoABB nodo, Paquete paquete, ResultadoOperacion resultado) {
        if (nodo == null) {
            resultado.setInsertado(true);
            resultado.setPaquete(paquete);
            return new NodoABB(paquete);
        }

        resultado.aumentarSaltos();
        if (paquete.getId() < nodo.dato.getId()) {
            nodo.izquierdo = insertar(nodo.izquierdo, paquete, resultado);
        } else if (paquete.getId() > nodo.dato.getId()) {
            nodo.derecho = insertar(nodo.derecho, paquete, resultado);
        } else {
            nodo.dato.setDestino(paquete.getDestino());
            nodo.dato.setCostoEnvio(paquete.getCostoEnvio());
            nodo.dato.setUrgente(paquete.isUrgente());
            resultado.setActualizado(true);
            resultado.setPaquete(nodo.dato);
        }

        return nodo;
    }

    public ResultadoOperacion buscar(int id) {
        ResultadoOperacion resultado = new ResultadoOperacion();
        NodoABB actual = raiz;

        while (actual != null) {
            if (actual.dato.getId() == id) {
                resultado.setPaquete(actual.dato);
                return resultado;
            }
            resultado.aumentarSaltos();
            actual = id < actual.dato.getId() ? actual.izquierdo : actual.derecho;
        }

        resultado.setMensaje("No se encontro el paquete en urgentes.");
        return resultado;
    }

    public ResultadoOperacion eliminar(int id) {
        ResultadoOperacion resultado = new ResultadoOperacion();
        raiz = eliminar(raiz, id, resultado);
        if (resultado.isEliminado()) {
            resultado.setMensaje("Paquete eliminado del listado urgente.");
        } else {
            resultado.setMensaje("No se encontro el paquete en urgentes.");
        }
        return resultado;
    }

    private NodoABB eliminar(NodoABB nodo, int id, ResultadoOperacion resultado) {
        if (nodo == null) {
            return null;
        }

        resultado.aumentarSaltos();
        if (id < nodo.dato.getId()) {
            nodo.izquierdo = eliminar(nodo.izquierdo, id, resultado);
            return nodo;
        }

        if (id > nodo.dato.getId()) {
            nodo.derecho = eliminar(nodo.derecho, id, resultado);
            return nodo;
        }

        resultado.setEliminado(true);
        resultado.setPaquete(nodo.dato);

        if (nodo.izquierdo == null) {
            return nodo.derecho;
        }
        if (nodo.derecho == null) {
            return nodo.izquierdo;
        }

        NodoABB sucesor = buscarMenor(nodo.derecho);
        nodo.dato = sucesor.dato;
        nodo.derecho = eliminarSucesor(nodo.derecho, sucesor.dato.getId());
        return nodo;
    }

    private NodoABB eliminarSucesor(NodoABB nodo, int id) {
        if (nodo == null) {
            return null;
        }
        if (id < nodo.dato.getId()) {
            nodo.izquierdo = eliminarSucesor(nodo.izquierdo, id);
            return nodo;
        }
        if (id > nodo.dato.getId()) {
            nodo.derecho = eliminarSucesor(nodo.derecho, id);
            return nodo;
        }
        if (nodo.izquierdo == null) {
            return nodo.derecho;
        }
        if (nodo.derecho == null) {
            return nodo.izquierdo;
        }
        NodoABB sucesor = buscarMenor(nodo.derecho);
        nodo.dato = sucesor.dato;
        nodo.derecho = eliminarSucesor(nodo.derecho, sucesor.dato.getId());
        return nodo;
    }

    private NodoABB buscarMenor(NodoABB nodo) {
        NodoABB actual = nodo;
        while (actual.izquierdo != null) {
            actual = actual.izquierdo;
        }
        return actual;
    }

    public boolean haySaturacion() {
        return hayDesequilibrioProfundo(raiz);
    }

    private boolean hayDesequilibrioProfundo(NodoABB nodo) {
        if (nodo == null) {
            return false;
        }
        int balance = altura(nodo.izquierdo) - altura(nodo.derecho);
        if (balance >= 10 || balance <= -10) {
            return true;
        }
        return hayDesequilibrioProfundo(nodo.izquierdo) || hayDesequilibrioProfundo(nodo.derecho);
    }

    private int altura(NodoABB nodo) {
        if (nodo == null) {
            return 0;
        }
        int izquierda = altura(nodo.izquierdo);
        int derecha = altura(nodo.derecho);
        return 1 + Math.max(izquierda, derecha);
    }
}
