package uce.edu.pa2.api.leccion;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String...args) {
        Quarkus.run(App.class,args);
    }

    public static class App implements QuarkusApplication{

        @Inject
        private LogisticaZarpeService logisticaZarpeService;

        @Override
        public int run(String... args) throws Exception {
            Crucero crucero = new Crucero("Barco 1", 1000, 100.0);
            logisticaZarpeService.autorizarSalida(crucero);
            return 0;
        }

    }

}
