package uce.edu.pa2.api.leccion;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ContadorGlobalVentas {

    private double totalDinero=0;

    public synchronized double contadorDinero(Crucero crucero){
        totalDinero+=crucero.getPrecioTicket()*crucero.getPasajerosBordo();
        return totalDinero;
    }

}
