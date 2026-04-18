package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePdf implements ComprobanteEstrategia {

    @Override
    public void enviar(String destino) {
        System.out.println("Generando PDF");
        System.out.println("Enviando PDF a " + destino);
    }

    

}
