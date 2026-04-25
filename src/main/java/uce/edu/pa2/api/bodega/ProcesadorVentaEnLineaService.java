package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


@ApplicationScoped
public class ProcesadorVentaEnLineaService {

    
    @Inject
    private TrakingVenta trakingVenta;
    @Inject //aqui como inyecto trackingVenta se crea un objeto
    private EstadisticasVentasGlobales estadisticasVentasGlobales;


    public void procesar(Venta venta) {
        
        this.trakingVenta.iniciar();
        
        System.out.println("Procesando pedido en Linea");
       try {
        Thread.sleep(100);
       } catch (Exception e) {
        
       }
        this.trakingVenta.finalizar();


    this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());

    }
}
