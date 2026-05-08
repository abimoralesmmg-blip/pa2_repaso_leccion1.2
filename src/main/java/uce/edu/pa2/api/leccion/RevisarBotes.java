package uce.edu.pa2.api.leccion;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class RevisarBotes implements ProtocolosSeguridad{

    @Override
    public void protocolo() {
        System.out.println("Revisar Botes");
    }
}
