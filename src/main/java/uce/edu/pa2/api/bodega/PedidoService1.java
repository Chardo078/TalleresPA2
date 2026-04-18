package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService1 {

    // @Inject
    // private NotificacionMail notificadorMail;

    @Inject
    private NotificadorSelector selector;

    @Inject 

    private ComprobanteSelector Cselector;

    
   




    public void registrar(Pedido pedido,PagoEstrategia pago) {
        System.out.println("Registrando pedido");
       System.out.println("cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        
        pago.realizar(pedido.getTotal());
     

        // NotificadorMail n1 = new NotificadorMail(); sin di
         //con Di por el contenedor
        Notificador notificador = this.selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido.getDestino(), "pedido registrado");
        
        ComprobanteEstrategia comprobante = this.Cselector.seleccionar(pedido.getDestino());
        comprobante.enviar(pedido.getDestino());

    }
}
