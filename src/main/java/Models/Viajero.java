package Models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor


public class Viajero {
    private String dni;
    private String nombre;
    private int edad;
    private String municipio;
    private TipoAbono tipoAbono;
    private int saldoPuntos;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("--ID: ");
        sb.append(dni);
        sb.append(" | ").append(nombre);
        sb.append(" | ").append(edad);
        sb.append(" | ").append(municipio);
        sb.append(" | ").append(tipoAbono);
        sb.append(" | ").append(saldoPuntos);

        return sb.toString();
    }
}

