/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package Services;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.json.Json;
import javax.json.JsonObject;
import javax.json.JsonObjectBuilder;

/**
 *
 * @author VICTUS
 */
@WebService(serviceName = "ServicioHorario")
public class ServicioHorario {

    /**
     * This is a sample web service operation
     */
    @WebMethod(operationName = "hello")
    public String hello(@WebParam(name = "name") String name) {

        TimeZone zonaHoraria = TimeZone.getTimeZone("America/Regina");

        Date fechaActual = new Date();

        SimpleDateFormat formatoFecha =
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        formatoFecha.setTimeZone(zonaHoraria);

        SimpleDateFormat formatoDia =
                new SimpleDateFormat("EEEE", new Locale("es", "ES"));

        formatoDia.setTimeZone(zonaHoraria);

        JsonObjectBuilder constructorJson = Json.createObjectBuilder();

        constructorJson.add("greeting", "Hello " + name);
        constructorJson.add(
                "currentDate",
                formatoFecha.format(fechaActual)
        );
        constructorJson.add(
                "dayOfWeek",
                formatoDia.format(fechaActual)
        );
        constructorJson.add(
                "timeZone",
                zonaHoraria.getID()
        );

        JsonObject resultado = constructorJson.build();

        return resultado.toString();
    }

    /**
     * Web service operation
     */
    @WebMethod(operationName = "getFecha")
    public String getFecha() {
        Date date = new Date();
        return date.toString();
    }
    @WebMethod(operationName = "getEmpleadoInfo")
public String getEmpleadoInfo(
        @WebParam(name = "codigo") String codigo) {

        JsonObject empleado = Json.createObjectBuilder()
                .add("nombre", codigo)
                .add("codigo", codigo)
                .add("area", "Desarrollo de Software")
                .add("sueldo", 1500.0)
                .build();

        return empleado.toString();
    }

    @WebMethod(operationName = "esBisiesto")
    public String esBisiesto(
            @WebParam(name = "anio") int anio) {

        boolean resultado;

        resultado = (anio % 4 == 0 && anio % 100 != 0)
                || (anio % 400 == 0);

        JsonObject json = Json.createObjectBuilder()
                .add("anio", anio)
                .add("esBisiesto", resultado)
                .build();

        return json.toString();
    }
}
