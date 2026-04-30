package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaServiceTiempo {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @MedirTiempo
    @Log
    public void procesar(Venta venta) {

     //   System.out.println("ENTRO AL MEOTODO CON LOS SIGUIENTES VALORES: "+venta.getCliente());

        System.out.println("Procesando pedido");
        try {
            Thread.sleep(100);
        } catch (Exception e) {

        }

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("TERMINANDO PEDIDO");
       // this.reprocesar(venta);

    }

    @MedirTiempo
    public void reprocesar(Venta venta) {

        System.out.println("Reprocesando pedido");
        try {
            Thread.sleep(250);
        } catch (Exception e) {

        }

        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("TERMINANDO Reproceso");

    }
}
