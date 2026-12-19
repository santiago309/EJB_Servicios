package ejb.ejb_servicios.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

@Path("calculadora")
public class Calculadora {

    @GET
    public Response mostrarFormulario(
            @QueryParam("a") Double a,
            @QueryParam("b") Double b,
            @QueryParam("operacion") String operacion) {
        
        StringBuilder html = new StringBuilder();
        html.append("<html>")
            .append("<head>")
            .append("<meta charset=\"UTF-8\">")
            .append("<title>Calculadora</title>")
            .append("</head>")
            .append("<body>")
            .append("<h2>Calculadora</h2>")
            .append("<form method='get'>")
            .append("Número A: <input type='number' step='any' name='a'><br>")
            .append("Número B: <input type='number' step='any' name='b'><br>")
            .append("Operación: ")
            .append("<select name='operacion'>")
            .append("<option value='+'>Suma</option>")
            .append("<option value='-'>Resta</option>")
            .append("<option value='*'>Multiplicación</option>")
            .append("<option value='/'>División</option>")
            .append("</select><br><br>")
            .append("<input type='submit' value='Calcular'>")
            .append("</form>");

        if (a != null && b != null && operacion != null) {
            try {
                double resultado;
                switch (operacion) {
                    case "+":
                        resultado = a + b;
                        break;
                    case "-":
                        resultado = a - b;
                        break;
                    case "*":
                        resultado = a * b;
                        break;
                    case "/":
                        if (b != 0) {
                            resultado = a / b;
                        } else {
                            html.append("<p style='color:red;'>Error: No se puede dividir por cero.</p>");
                            html.append("</body></html>");
                            return Response.ok(html.toString(), "text/html; charset=UTF-8").build();
                        }
                        break;
                    default:
                        html.append("<p style='color:red;'>Error: Operación no soportada.</p>");
                        html.append("</body></html>");
                        return Response.ok(html.toString(), "text/html; charset=UTF-8").build();
                }
                html.append("<p><strong>Resultado: ").append(resultado).append("</strong></p>");
            } catch (Exception e) {
                html.append("<p style='color:red;'>Error interno: ").append(e.getMessage()).append("</p>");
            }
        }

        html.append("</body></html>");
        return Response.ok(html.toString(), "text/html; charset=UTF-8").build();
    }
}
