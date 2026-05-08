package uce.edu.pa2.api.leccion;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@Dependent
public class LogisticaZarpeService {

    @Inject
    private ContadorGlobalVentas contadorGlobalVentas;

    @Inject
    private Instance <ProtocolosSeguridad> protocolosSeguridad;

    @ValidarZarpe
    public void autorizarSalida (Crucero crucero){
        for (ProtocolosSeguridad protocolo : protocolosSeguridad) {
            protocolo.protocolo();
        }
        contadorGlobalVentas.contadorDinero(crucero);
        System.out.println("Autorizacion Exitosa");



    }

}
