public class Paquete {
    private final int id;
    private String destino;
    private double costoEnvio;
    private boolean urgente;

    public Paquete(int id, String destino, double costoEnvio, boolean urgente) {
        this.id = id;
        this.destino = destino;
        this.costoEnvio = costoEnvio;
        this.urgente = urgente;
    }

    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(double costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public boolean isUrgente() {
        return urgente;
    }

    public void setUrgente(boolean urgente) {
        this.urgente = urgente;
    }

    public void aplicarRecargo() {
        this.costoEnvio = this.costoEnvio * 1.15;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Destino: " + destino
                + " | Costo: " + String.format("%.2f", costoEnvio)
                + " | Urgente: " + (urgente ? "Si" : "No");
    }
}
