package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.logging.LogRuntimeConfig.SyslogConfig;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(1)
public class LogInterceptor {

    @AroundInvoke // le dice al metodo que se va a ejecutar
                  // alrededor de la ejecucion de un metodo

    public Object medir(InvocationContext context) throws Exception {

        System.out.println("se ejecuto Log antes del metodo");

        System.out.println("Intereceptado el metodo: " + context.getMethod().getName());
        Object[] args= context.getParameters();

        for(int i=0;i<args.length;i++){

            System.out.println("argumentos : "+args[i] );
            Object obj = args[i];
            Venta venta =(Venta)obj;
            System.out.println(venta.getCliente());
            System.out.println(venta.getTotal());

        }
        
        
        Object resultado = context.proceed();

        return resultado;
    }

}
