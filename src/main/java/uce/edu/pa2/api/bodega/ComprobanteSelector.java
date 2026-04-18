package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ComprobanteSelector {

    @Inject
    private ComprobantePdf pdf;
    @Inject
    private ComprobanteFisico fisico;

    public ComprobanteEstrategia seleccionar(String destino) {
        if (destino != null && !destino.trim().isEmpty()) {
            return pdf;
        } else {
            return fisico;
        }
    }

}
