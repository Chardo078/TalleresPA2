package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.ApplicationPath;

@ApplicationScoped

public class DescuentoMayoritario implements Descuento {

    @Override
    public double aplicar(double valor) {

        if (valor > 1000) {
            System.out.println("Aplicando Descuento de Mayorista por superar los 1000$");
            return valor - 0.10;

        } else {
            System.out.println("Descuento  por Mayorista no alcanzado");
            return valor;
        }
    }

}
