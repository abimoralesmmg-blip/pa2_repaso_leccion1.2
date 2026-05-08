package uce.edu.pa2.api.leccion;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class ActivarRadar implements ProtocolosSeguridad{

    @Override
    public void protocolo() {
        System.out.println("Activar Radar");
    }

}
