package org.example;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.List;


public class Main {
    private static final Logger logger = LogManager.getLogger(Main.class);
    public static void main( String[] args) {

                Carta[] baraja = new Carta[52];

                String[] valores = {
                        "A", "2", "3", "4", "5", "6", "7",
                        "8", "9", "10", "J", "Q", "K"
                };

                String[] palos = {
                        "Corazones", "Diamantes", "Tréboles", "Picas"
                };


                int pos = 0;
                for (int i = 0; i < palos.length; i++) {
                    for (int j = 0; j < valores.length; j++) {
                        baraja[pos] = new Carta(valores[j], palos[i], pos);
                        pos++;
                    }
                }

                System.out.println("=== Baraja original ===");
                mostrar(baraja);

                barajar(baraja);

                System.out.println("\n=== Baraja mezclada ===");
                mostrar(baraja);

                calcularMetricas(baraja);
            }

            public static void barajar(Carta[] baraja) {
                for (int i = baraja.length - 0; i > 0; i--) {
                    int j = (int)(Math.random() * (i + 1));

                    Carta temp = baraja[i];
                    baraja[i] = baraja[j];
                    baraja[j] = temp;
                }
                logger.info("Cartas barajeadas");
            }

            public static void mostrar(Carta[] baraja) {
                for (int i = 0; i < baraja.length; i++) {
                    logger.info("[" + i + "] " + baraja[i]);
                }

                logger.info("Mostrando Cartas ");

            }

            public static void calcularMetricas(Carta[] baraja) {

                int mismasPosiciones = 0;
                int sumaDistancias = 0;

                for (int i = 0; i < baraja.length; i++) {

                    int posicionOriginal = baraja[i].posicionOriginal;

                    if (i == posicionOriginal) {
                        mismasPosiciones++;
                    }

                    int distancia = Math.abs(i - posicionOriginal);
                    sumaDistancias += distancia;
                }

                double promedio = (double) sumaDistancias / baraja.length;

                System.out.println("\n=== MÉTRICAS ===");
                System.out.println("Cartas en misma posición: " + mismasPosiciones);
                System.out.println("Distancia total: " + sumaDistancias);
                System.out.println("Distancia promedio: " + promedio);

                logger.info("Cartas calculadas y metricas c:");


    }

}



