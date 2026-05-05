package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class DescuentoLunesRegalones implements Descuento {


      @Override
    public double aplicar(double valor) {

        System.out.println("APLICANDO Descuento LunesRegalones");
        double valorADescontar = valor * 0.10;

        return valor - valorADescontar;
    }
}
