package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobanteFisico implements ComprobanteEstrategia {

    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Generando comprobante físico");
        System.out.println("Enviando comprobante físico a " + destino);
    }

}
