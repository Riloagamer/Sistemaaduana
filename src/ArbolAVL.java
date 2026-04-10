public class ArbolAVL {
    private NodoAVL raiz;

    public ResultadoOperacion insertarOActualizar(Paquete paquete) {
        ResultadoOperacion resultado = new ResultadoOperacion();
        raiz = insertarOActualizar(raiz, paquete, resultado);
        if (resultado.isInsertado()) {
            resultado.setMensaje("Paquete registrado en el historico.");
        } else if (resultado.isActualizado()) {
            resultado.setMensaje("ID repetido: se actualizo el paquete y se aplico el recargo del 15%.");
        }
        return resultado;
    }

    private NodoAVL insertarOActualizar(NodoAVL nodo, Paquete paquete, ResultadoOperacion resultado) {
        if (nodo == null) {
            resultado.setInsertado(true);
            resultado.setPaquete(paquete);
            return new NodoAVL(paquete);
        }

        resultado.aumentarSaltos();
        if (paquete.getId() < nodo.dato.getId()) {
            nodo.izquierdo = insertarOActualizar(nodo.izquierdo, paquete, resultado);
        } else if (paquete.getId() > nodo.dato.getId()) {
            nodo.derecho = insertarOActualizar(nodo.derecho, paquete, resultado);
        } else {
            nodo.dato.setDestino(paquete.getDestino());
            nodo.dato.setCostoEnvio(paquete.getCostoEnvio());
            nodo.dato.aplicarRecargo();
            nodo.dato.setUrgente(paquete.isUrgente());
            resultado.setActualizado(true);
            resultado.setPaquete(nodo.dato);
            return nodo;
        }

        actualizarAltura(nodo);
        return balancear(nodo);
    }

    public ResultadoOperacion buscar(int id) {
        ResultadoOperacion resultado = new ResultadoOperacion();
        NodoAVL actual = raiz;

        while (actual != null) {
            if (actual.dato.getId() == id) {
                resultado.setPaquete(actual.dato);
                return resultado;
            }
            resultado.aumentarSaltos();
            actual = id < actual.dato.getId() ? actual.izquierdo : actual.derecho;
        }

        resultado.setMensaje("No se encontro el paquete en el historico.");
        return resultado;
    }

    public void listarEnOrden() {
        if (raiz == null) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        listarEnOrden(raiz);
    }

    private void listarEnOrden(NodoAVL nodo) {
        if (nodo == null) {
            return;
        }
        listarEnOrden(nodo.izquierdo);
        System.out.println(nodo.dato);
        listarEnOrden(nodo.derecho);
    }

    public void listarPorRango(int idMin, int idMax) {
        if (raiz == null) {
            System.out.println("No hay paquetes registrados.");
            return;
        }
        boolean encontro = listarPorRango(raiz, idMin, idMax, false);
        if (!encontro) {
            System.out.println("No hay paquetes dentro del rango indicado.");
        }
    }

    private boolean listarPorRango(NodoAVL nodo, int idMin, int idMax, boolean encontro) {
        if (nodo == null) {
            return encontro;
        }

        if (idMin < nodo.dato.getId()) {
            encontro = listarPorRango(nodo.izquierdo, idMin, idMax, encontro);
        }

        if (nodo.dato.getId() >= idMin && nodo.dato.getId() <= idMax) {
            System.out.println(nodo.dato);
            encontro = true;
        }

        if (idMax > nodo.dato.getId()) {
            encontro = listarPorRango(nodo.derecho, idMin, idMax, encontro);
        }

        return encontro;
    }

    private int altura(NodoAVL nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    private void actualizarAltura(NodoAVL nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }

    private int factorBalance(NodoAVL nodo) {
        return nodo == null ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    private NodoAVL balancear(NodoAVL nodo) {
        int balance = factorBalance(nodo);

        if (balance > 1) {
            if (factorBalance(nodo.izquierdo) < 0) {
                nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            }
            return rotarDerecha(nodo);
        }

        if (balance < -1) {
            if (factorBalance(nodo.derecho) > 0) {
                nodo.derecho = rotarDerecha(nodo.derecho);
            }
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVL rotarDerecha(NodoAVL padre) {
        NodoAVL hijo = padre.izquierdo;
        NodoAVL temporal = hijo.derecho;

        hijo.derecho = padre;
        padre.izquierdo = temporal;

        actualizarAltura(padre);
        actualizarAltura(hijo);
        return hijo;
    }

    private NodoAVL rotarIzquierda(NodoAVL padre) {
        NodoAVL hijo = padre.derecho;
        NodoAVL temporal = hijo.izquierdo;

        hijo.izquierdo = padre;
        padre.derecho = temporal;

        actualizarAltura(padre);
        actualizarAltura(hijo);
        return hijo;
    }
}
