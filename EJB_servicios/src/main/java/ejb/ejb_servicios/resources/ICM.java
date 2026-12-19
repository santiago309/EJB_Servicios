package ejb.ejb_servicios.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;

@Path("imc")
public class ICM {

    @GET
    public Response calcularIMC(
            @QueryParam("peso") Double peso,
            @QueryParam("altura") Double altura) {

        StringBuilder html = new StringBuilder();
        html.append("<html>")
            .append("<head>")
            .append("<meta charset=\"UTF-8\">")
            .append("<title>Calculadora de IMC</title>")
            .append("</head>")
            .append("<body>")
            .append("<h2>Calculadora de IMC</h2>")
            .append("<form method='get'>")
            .append("Peso (kg): <input type='number' step='any' name='peso'><br>")
            .append("Altura (m): <input type='number' step='any' name='altura'><br><br>")
            .append("<input type='submit' value='Calcular IMC'>")
            .append("</form>");

        if (peso != null && altura != null) {
            if (altura <= 0 || peso <= 0) {
                html.append("<p style='color:red;'>Peso y altura deben ser mayores que cero.</p>");
            } else {
                double imc = peso / (altura * altura);
                String clasificacion;

                if (imc < 18.5) {
                    clasificacion = "Bajo peso";
                } else if (imc < 24.9) {
                    clasificacion = "Peso normal";
                } else if (imc < 29.9) {
                    clasificacion = "Sobrepeso";
                } else {
                    clasificacion = "Obesidad";
                }

                html.append("<p><strong>IMC: ")
                    .append(String.format("%.2f", imc))
                    .append(" (").append(clasificacion).append(")</strong></p>");
            }
        }

        html.append("</body></html>");
        return Response.ok(html.toString(), "text/html; charset=UTF-8").build();
    }
}

