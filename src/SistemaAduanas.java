import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SistemaAduanas {
    private final ArbolAVL historico;
    private final ArbolBinarioBusqueda urgentes;

    public SistemaAduanas() {
        this.historico = new ArbolAVL();
        this.urgentes = new ArbolBinarioBusqueda();
    }

    public void registrarPaquete(int id, String destino, double costo, boolean urgente) {
        Paquete nuevoPaquete = new Paquete(id, destino, costo, urgente);
        ResultadoOperacion resultadoHistorico = historico.insertarOActualizar(nuevoPaquete);
        imprimirSaltos("historico AVL", resultadoHistorico.getSaltos());
        System.out.println(resultadoHistorico.getMensaje());

        Paquete registro = resultadoHistorico.getPaquete();
        if (urgente) {
            registro.setUrgente(true);
            ResultadoOperacion resultadoUrgente = urgentes.insertar(registro);
            imprimirSaltos("patio BST", resultadoUrgente.getSaltos());
            System.out.println(resultadoUrgente.getMensaje());
            revisarSaturacion();
        } else if (resultadoHistorico.isActualizado()) {
            ResultadoOperacion retiroUrgente = urgentes.eliminar(id);
            if (retiroUrgente.isEliminado() && retiroUrgente.getPaquete() != null) {
                retiroUrgente.getPaquete().setUrgente(false);
                System.out.println("El paquete ya no figura como urgente.");
            }
        }
    }

    public void buscarEnHistorico(int id) {
        ResultadoOperacion resultado = historico.buscar(id);
        imprimirSaltos("busqueda en historico AVL", resultado.getSaltos());
        if (resultado.getPaquete() != null) {
            System.out.println(resultado.getPaquete());
        } else {
            System.out.println(resultado.getMensaje());
        }
    }

    public void buscarUrgente(int id) {
        ResultadoOperacion resultado = urgentes.buscar(id);
        imprimirSaltos("busqueda en urgentes BST", resultado.getSaltos());
        if (resultado.getPaquete() != null) {
            System.out.println(resultado.getPaquete());
        } else {
            System.out.println(resultado.getMensaje());
        }
    }

    public void buscarPorRango(int idMin, int idMax) {
        System.out.println("Paquetes entre " + idMin + " y " + idMax + ":");
        historico.listarPorRango(idMin, idMax);
    }

    public void listarTodos() {
        System.out.println("Listado completo de paquetes:");
        historico.listarEnOrden();
    }

    public void despacharPaquete(int id) {
        ResultadoOperacion resultadoHistorico = historico.buscar(id);
        imprimirSaltos("busqueda previa al despacho en AVL", resultadoHistorico.getSaltos());
        if (resultadoHistorico.getPaquete() == null) {
            System.out.println("No existe ese paquete en el historico.");
            return;
        }

        Paquete paquete = resultadoHistorico.getPaquete();
        if (!paquete.isUrgente()) {
            System.out.println("El paquete existe, pero no esta marcado como urgente.");
            return;
        }

        ResultadoOperacion resultadoUrgente = urgentes.eliminar(id);
        imprimirSaltos("eliminacion en urgentes BST", resultadoUrgente.getSaltos());
        if (resultadoUrgente.isEliminado()) {
            paquete.setUrgente(false);
            System.out.println("Paquete despachado. Se retiro del BST y quedo guardado en el AVL.");
        } else {
            System.out.println("No se pudo despachar porque no estaba en el BST.");
        }
        revisarSaturacion();
    }

    public void actualizarDestino(int id, String nuevoDestino) {
        ResultadoOperacion resultado = historico.buscar(id);
        imprimirSaltos("busqueda para actualizar destino en AVL", resultado.getSaltos());
        if (resultado.getPaquete() == null) {
            System.out.println("No existe un paquete con ese ID.");
            return;
        }

        resultado.getPaquete().setDestino(nuevoDestino);
        System.out.println("Destino actualizado: " + resultado.getPaquete());
    }

    public void eliminarUrgente(int id) {
        ResultadoOperacion resultado = urgentes.eliminar(id);
        imprimirSaltos("eliminacion de urgentes BST", resultado.getSaltos());
        if (resultado.isEliminado()) {
            resultado.getPaquete().setUrgente(false);
            System.out.println("El paquete fue retirado del listado urgente, pero sigue en el historico.");
        } else {
            System.out.println(resultado.getMensaje());
        }
        revisarSaturacion();
    }

    public void cargarArchivo(String nombreArchivo) {
        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            int cantidad = 0;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",");
                if (partes.length != 4) {
                    System.out.println("Linea ignorada por formato invalido: " + linea);
                    continue;
                }

                int id = Integer.parseInt(partes[0].trim());
                String destino = partes[1].trim();
                double costo = Double.parseDouble(partes[2].trim());
                boolean urgente = Boolean.parseBoolean(partes[3].trim());

                registrarPaquete(id, destino, costo, urgente);
                cantidad++;
            }

            System.out.println("Archivo cargado correctamente. Registros leidos: " + cantidad);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }
    }

    private void revisarSaturacion() {
        if (urgentes.haySaturacion()) {
            System.out.println("Alerta de Saturacion");
        }
    }

    private void imprimirSaltos(String operacion, int saltos) {
        System.out.println("Saltos en " + operacion + ": " + saltos);
    }
}
