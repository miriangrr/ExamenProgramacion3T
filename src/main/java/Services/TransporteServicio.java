package Services;

import Models.TipoAbono;
import Models.Viaje;
import Models.Viajero;

import java.time.LocalDate;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

public class TransporteServicio {
    private final List<Viajero> viajeros;
    private final List<Viaje> viajes;

    public TransporteServicio(List<Viajero> viajeros, List<Viaje> viajes) {
        this.viajeros = viajeros;
        this.viajes = viajes;
    }
    //Consulta 1 — Viajes de una línea concreta ordenados por hora


    public List<Viaje> getViajesPorLinea(String linea) {
        return viajes.stream()
                .filter(viaje -> viaje.getLineaTransporte().equals("L1"))
                .sorted(Comparator.comparing(Viaje::getHoraViaje).reversed())
                .toList();
    }

    //
    //Consulta 2 — Viajeros con incidencias
    //Método: List<String> getViajerosConIncidencias()

    public List<String> getViajerosConIncidencias() {
        return viajes.stream()
                .filter(Viaje::isIncidencia)
                .map(Viaje::getViajero)
                .map(Viajero::getNombre)
                .sorted()
                .toList();
    }


    //Consulta 3 — Primer viaje del día
    //Método: Optional<Viaje> getPrimerViaje(LocalDate fecha)
    //

    public Optional<Viaje> getPrimerViaje(LocalDate fecha) {
        return viajes.stream()
                .filter(viaje -> viaje.getFechaViaje().equals(fecha))
                .min(Comparator.comparing(Viaje::getFechaViaje));
    }

    //Consulta 4 — Viajes largos
    //Método: List<Viaje> getViajesLargos(int minutos)
    //
    public List<Viaje> getViajesLargos(int minutos) {
        return viajes.stream()
                .filter(viaje -> viaje.getDuracionMinutos() > minutos)
                .sorted(Comparator.comparing(Viaje::getDuracionMinutos).reversed())
                .toList();
    }


    //Consulta 5 — Top 5 viajes más largos

    public List<String> getTop5ViajesPorDuracion() {
        return viajes.stream()
                .sorted(Comparator.comparing(Viaje::getDestino))
                .limit(5)
                .map(Viaje::toString)
                .toList();
    }

    //Consulta 6 — Gasto total por viajero
    //Método: Map<String, Double> getGastoTotalPorViajero()
    //
    public Map<String, Double> getGastoTotalPorViajero() {
        return viajes.stream()
                .collect(Collectors.groupingBy(viaje -> viaje.getViajero().getNombre(),
                        Collectors.summingDouble(Viaje::getPrecio)));
    }



    //Consulta 7 — Duración media por línea

    public Map<String, Double> getDuracionMediaPorLinea() {
        return viajes.stream()
                .collect(Collectors.groupingBy(
                        Viaje::getLineaTransporte,
                        Collectors.averagingInt(Viaje::getDuracionMinutos)
                ));
    }


    //
    //Consulta 8 — Número de viajes por mes
    //Método: Map<Integer, Long> getViajesPorMes()
    //

    public Map<Month, Long> getViajesPorMes() {
        return viajes.stream()
                .collect(Collectors.groupingBy(viaje -> viaje.getFechaViaje().getMonth(),
                        Collectors.counting()));

    }

    //Consulta 9 — Municipios con incidencias


    public Set<String> getMunicipiosConIncidencias(){
        return viajes.stream()
                .filter(Viaje::isIncidencia)
                .map(viaje -> viaje.getViajero().getMunicipio())
                .collect(Collectors.toCollection(TreeSet::new));
    }


    //Consulta 10 — Estadísticas de duración de viajes


    public void getEstadisticasDuracion() {
        IntSummaryStatistics estadisticasViaj = viajes.stream()
                .mapToInt(Viaje::getDuracionMinutos)
                .summaryStatistics();

        System.out.println("Media: " + estadisticasViaj.getAverage());
        System.out.println("Duración mínima: " + estadisticasViaj.getMin());
        System.out.println("Duración máxima: " + estadisticasViaj.getMax());
        System.out.println("Suma total de minutos: " + estadisticasViaj.getSum());
    }


    //Consulta 11 — Viajes gratuitos o de bajo coste

    public List<String> getViajesBaratos(double precioMax) {
        return viajes.stream()
                .filter(viaje -> viaje.getPrecio() < precioMax)
                .sorted(Comparator.comparing(viaje -> viaje.getPrecio() > 100))
                .map(Viaje::toString)
                .toList();
    }



    //Consulta 12 — Comprobar si todos los viajeros ANUALES superan 100 puntos
    //Método: boolean todosAnualesSuperanPuntos(int puntos)

    public boolean todosAnualesSuperanPuntos(int puntos) {
        return viajeros.stream()
                .filter(viajero -> viajero.getTipoAbono() == TipoAbono.ANUAL)
                .allMatch(viajero -> viajero.getSaldoPuntos() > 100);

    }

    //Consulta 13 — Mostrar el gasto de los viajeros en un mes concreto
    //Método: Map<String, Double> getGastoPorViajeroEnMes(int mes) Dado un mes (valor numérico 1–12), mostrar el gasto total de cada viajero que haya realizado algún viaje ese mes.
    //Streams: filter, collect, groupingBy, summingDouble
    //
    public Map<String, Double> getGastoPorViajeroEnMes(int mes) {
        return viajes.stream()
                .filter(viaje -> viaje.getFechaViaje().getMonthValue() == mes)
                .collect(Collectors.groupingBy(viaje -> viaje.getViajero().getNombre(),
                        Collectors.summingDouble(Viaje::getPrecio)));
    }



    //Consulta 14 — Línea con más incidencias
    //Método: Optional<String> getLineaConMasIncidencias()
    //
    //Obtener la línea de transporte que ha acumulado más viajes con incidencia.
    //Hay que sacar el máximo del EntrySet (el valor) ordenado por valor.
    //
    //Streams: filter, collect, groupingBy, counting, max
    //


    public Optional<String> getLineaConMasIncidencias() {
        return viajes.stream()
                .filter(v -> v.isIncidencia()) //
                .collect(Collectors.groupingBy(
                        v -> v.getLineaTransporte(),
                        Collectors.counting()
                ))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }


 //Consulta 15 — Viajeros con abono OCASIONAL y gasto alto
       //Método: List<String> getOcasionalesGastoAlto(double umbral)
       //
       //Obtener los nombres de los viajeros con tipo de abono OCASIONAL cuyo gasto
       //
       //total acumulado supere el umbral dado.
       //Streams: filter, collect, groupingBy, summingDouble, filter sobre entryset.stream()


}
