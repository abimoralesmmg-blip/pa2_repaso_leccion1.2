package uce.edu.pa2.api.leccion;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@ValidarZarpe
@Interceptor
@Priority(1)

public class InterceptorValidarZarpe {


    @AroundInvoke
    public Object validar (InvocationContext context) throws Exception {
       Crucero crucero = (Crucero) context.getParameters()[0];

      if (crucero.getPasajerosBordo() ==0 || crucero.getPasajerosBordo() > crucero.getCapacidadMaxima()) {
        System.out.println("Zarpe Cancelado: Problemas de ocupación");
        return null;
      }
      System.out.println("Zarpe Seguro");
       return context.proceed();
    }

}
