package uce.edu.pa2.api.leccion;

public class Crucero {

    private String nombreBarco;
    private int capacidadMaxima =1000;
    private int pasajerosBordo;
    private double precioTicket;

    
    public Crucero() {
    }
    
    public Crucero(String nombreBarco, int pasajerosBordo, double precioTicket) {
        this.nombreBarco = nombreBarco;
        this.pasajerosBordo = pasajerosBordo;
        this.precioTicket = precioTicket;
    }

    public String getNombreBarco() {
        return nombreBarco;
    }

    public void setNombreBarco(String nombreBarco) {
        this.nombreBarco = nombreBarco;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getPasajerosBordo() {
        return pasajerosBordo;
    }

    public void setPasajerosBordo(int pasajerosBordo) {
        this.pasajerosBordo = pasajerosBordo;
    }

    public double getPrecioTicket() {
        return precioTicket;
    }

    public void setPrecioTicket(double precioTicket) {
        this.precioTicket = precioTicket;
    }

    

}
