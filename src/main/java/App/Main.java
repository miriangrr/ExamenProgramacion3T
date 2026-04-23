package App;

import Models.Viaje;
import Models.Viajero;
import Services.TransporteServicio;
import Utils.CsvLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        List<Viajero> viajeros = CsvLoader.cargarViajeros("src/main/resources/viajeros.csv");
        List<Viaje> viajes = CsvLoader.cargarViajes("src/main/resources/viajes.csv", viajeros);
        // viajes.forEach(System.out::println);
        // viajeros.forEach(System.out::println);
        TransporteServicio cs = new TransporteServicio(viajeros, viajes);


        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println(" Viajes de una línea concreta ordenados por hora");
            System.out.println("Viajeros con incidencias");
            System.out.println("Primer viaje del día");
            System.out.println("Viajes largos");
            System.out.println("Top 5 viajes más largos\n");
            System.out.println("");
            System.out.println("Gasto total por viajero");
            System.out.println(" Duración media por línea\n");
            System.out.println(" Número de viajes por mes\n");
            System.out.println(" Municipios con incidencias\n");
            System.out.println(" Estadísticas de duración de viajes\n");
            System.out.println("Viajes gratuitos o de bajo coste\n");
            System.out.println("Comprobar si todos los viajeros ANUALES superan 100 puntos\n");
            System.out.println(" Mostrar el gasto de los viajeros en un mes concreto");
            System.out.println("Línea con más incidencias\n");
            System.out.println("Viajeros con abono OCASIONAL y gasto alto");
            System.out.println("0.Salir");

            opcion = sc.nextInt();
            sc.nextLine();


            switch (opcion) {
                case 0:
                    System.out.println("Saliendo…,gracias por usar el programa");
                    break;
                case 1:
                    System.out.println("----------------------1 Consulta------------------------");
                    cs.getViajesPorLinea("L1").forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("------------------------2 consulta--------------------------");
                    cs.getViajerosConIncidencias().forEach(System.out::println);


                case 3:
                    System.out.println("--------------------------3 consulta---------------------------");
                    



                case 4:
                    System.out.println("--------------------------4 consulta------------------------------ ");
                  cs.getViajesLargos(50).forEach(System.out::println);

                case 5:
                    System.out.println("------------------------------5 consulta-------------------------");
                  cs.getTop5ViajesPorDuracion().forEach(System.out::println);
                case 6:
                    System.out.println("----------------------------------6 consulta----------------------");
                    cs.getGastoTotalPorViajero()
                            .forEach((k,v) -> IO.println(k + ": " + v));

                case 7:
                    System.out.println("----------------------------------7 consulta---------------------------");
                    cs.getDuracionMediaPorLinea()
                            .forEach((k,v) -> IO.println(k + ": " + v));

                case 8:
                    System.out.println("-----------------------------8 consulta-----------------------------");
                    cs.getViajesPorMes()
                            .forEach((k,v) -> IO.println(k + ": " + v));
                case 9:
                    System.out.println("----------------------------9 consulta-------------------------");
                    cs.getMunicipiosConIncidencias().forEach(System.out::println);
                case 10:


                case 11:
                    System.out.println("----------------------------11 Consulta---------------------------");
                   cs.getViajesBaratos(200).forEach(System.out::println);

                case 12:
                    System.out.println("-------------------------------12 consulta----------------------------");
                    System.out.println(cs.todosAnualesSuperanPuntos(100));

                case 13:
                    System.out.println("------------------------------13 consulta-------------------------------");
                    System.out.println(cs.getGastoPorViajeroEnMes(2));
                case 14:
                    System.out.println("-------------------------------14 consulta-----------------------------");
                    System.out.println(cs.getLineaConMasIncidencias());







            }

        } while (opcion != 0);

    }
}