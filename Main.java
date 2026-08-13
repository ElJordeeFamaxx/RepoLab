import java.util.Scanner;

public class Main {

        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.println("==============================");
                System.out.println("       BATALLA DIGIMON");
                System.out.println("==============================");

                System.out.print("Nombre del entrenador 1: ");
                Entrenador entrenador1 = new Entrenador(scanner.nextLine());

                System.out.print("Nombre del entrenador 2: ");
                Entrenador entrenador2 = new Entrenador(scanner.nextLine());

                // Digievoluciones

                Digievolucion adult = new Digievolucion(
                                "Adult",
                                TipoEfecto.AUMENTAR_ATAQUE,
                                15,
                                30);

                Digievolucion mega = new Digievolucion(
                                "Mega",
                                TipoEfecto.AUMENTAR_DEFENSA,
                                20,
                                30);

                Digievolucion ultimate = new Digievolucion(
                                "Ultimate",
                                TipoEfecto.DANAR_ENEMIGO,
                                10,
                                30);

                // Digimon entrenador 1

                entrenador1.agregarDigimon(
                                new Digimon(
                                                "Agumon",
                                                TipoDigimon.FUEGO,
                                                50,
                                                30,
                                                adult),
                                1);

                entrenador1.agregarDigimon(
                                new Digimon(
                                                "Divermon",
                                                TipoDigimon.AGUA,
                                                45,
                                                40,
                                                mega),
                                2);

                entrenador1.agregarDigimon(
                                new Digimon(
                                                "Palmon",
                                                TipoDigimon.PLANTA,
                                                40,
                                                35,
                                                ultimate),
                                3);

                entrenador1.agregarDigimon(
                                new Digimon(
                                                "Thundermon",
                                                TipoDigimon.ELECTRICO,
                                                48,
                                                32,
                                                adult),
                                4);

                // Digimon entrenador 2

                entrenador2.agregarDigimon(
                                new Digimon(
                                                "Biyomon",
                                                TipoDigimon.FUEGO,
                                                46,
                                                32,
                                                mega),
                                1);

                entrenador2.agregarDigimon(
                                new Digimon(
                                                "Zudomon",
                                                TipoDigimon.AGUA,
                                                44,
                                                38,
                                                adult),
                                2);

                entrenador2.agregarDigimon(
                                new Digimon(
                                                "Floramon",
                                                TipoDigimon.PLANTA,
                                                42,
                                                34,
                                                ultimate),
                                3);

                entrenador2.agregarDigimon(
                                new Digimon(
                                                "Jupitermon",
                                                TipoDigimon.ELECTRICO,
                                                47,
                                                31,
                                                mega),
                                4);

                Batalla batalla = new Batalla(entrenador1, entrenador2);

                // Cuatro rondas

                for (int ronda = 1; ronda <= 4; ronda++) {

                        System.out.println();
                        System.out.println(
                                        "========== RONDA " + ronda + " ==========");

                        Digimon digimon1 = elegirDigimon(scanner, entrenador1);

                        Digimon digimon2 = elegirDigimon(scanner, entrenador2);

                        System.out.println();

                        System.out.println(
                                        digimon1.getNombre()
                                                        + " VS "
                                                        + digimon2.getNombre());

                        System.out.println(
                                        digimon1.getTipo()
                                                        + " VS "
                                                        + digimon2.getTipo());

                        int accion1 = elegirAccion(scanner, entrenador1);

                        int accion2 = elegirAccion(scanner, entrenador2);

                        int ataque1 = batalla.calcularAtaqueTotal(
                                        digimon1,
                                        digimon2);

                        int ataque2 = batalla.calcularAtaqueTotal(
                                        digimon2,
                                        digimon1);

                        // Efectos de la ronda anterior

                        ataque1 = batalla.aplicarEfectoAnterior(
                                        1,
                                        ataque1);

                        ataque2 = batalla.aplicarEfectoAnterior(
                                        2,
                                        ataque2);

                        // Digievolucion entrenador 1

                        if (accion1 == 2) {

                                Digievolucion digi = digimon1.getDigievolucion();

                                System.out.println();

                                System.out.println(
                                                digimon1.getNombre()
                                                                + " intenta usar "
                                                                + digi.getNombre());

                                if (digi.intentarActivar()) {

                                        System.out.println(
                                                        "La Digievolucion se activo.");

                                        if (digi.getEfecto() == TipoEfecto.DANAR_ENEMIGO) {

                                                ataque2 = batalla.aplicarDanoEnemigo(
                                                                digimon1,
                                                                ataque2);

                                        } else {

                                                ataque1 = batalla.usarDigievolucion(
                                                                digimon1,
                                                                1,
                                                                ataque1);
                                        }

                                } else {

                                        System.out.println(
                                                        "La Digievolucion no se activo.");
                                }
                        }

                        // Digievolucion entrenador 2

                        if (accion2 == 2) {

                                Digievolucion digi = digimon2.getDigievolucion();

                                System.out.println();

                                System.out.println(
                                                digimon2.getNombre()
                                                                + " intenta usar "
                                                                + digi.getNombre());

                                if (digi.intentarActivar()) {

                                        System.out.println(
                                                        "La Digievolucion se activo.");

                                        if (digi.getEfecto() == TipoEfecto.DANAR_ENEMIGO) {

                                                ataque1 = batalla.aplicarDanoEnemigo(
                                                                digimon2,
                                                                ataque1);

                                        } else {

                                                ataque2 = batalla.usarDigievolucion(
                                                                digimon2,
                                                                2,
                                                                ataque2);
                                        }

                                } else {

                                        System.out.println(
                                                        "La Digievolucion no se activo.");
                                }
                        }

                        // Mostrar ataques

                        System.out.println();

                        System.out.println(
                                        digimon1.getNombre()
                                                        + " - Ataque total: "
                                                        + ataque1);

                        System.out.println(
                                        digimon2.getNombre()
                                                        + " - Ataque total: "
                                                        + ataque2);

                        // Ganador de la ronda

                        int resultado = batalla.determinarGanadorRonda(
                                        ataque1,
                                        ataque2);

                        if (resultado == 1) {

                                System.out.println(
                                                "Gana "
                                                                + entrenador1.getNombre());

                        } else if (resultado == 2) {

                                System.out.println(
                                                "Gana "
                                                                + entrenador2.getNombre());

                        } else {

                                System.out.println("Empate");
                        }

                        // Marcador

                        System.out.println(
                                        "Marcador: "
                                                        + entrenador1.getNombre()
                                                        + " "
                                                        + entrenador1.getRondasGanadas()
                                                        + " - "
                                                        + entrenador2.getRondasGanadas()
                                                        + " "
                                                        + entrenador2.getNombre());

                        batalla.avanzarRonda();
                }

                // Resultado final

                Entrenador ganador = batalla.determinarGanadorBatalla();

                System.out.println();
                System.out.println("==============================");
                System.out.println("       RESULTADO FINAL");
                System.out.println("==============================");

                System.out.println(
                                entrenador1.getNombre()
                                                + ": "
                                                + entrenador1.getRondasGanadas()
                                                + " rondas");

                System.out.println(
                                entrenador2.getNombre()
                                                + ": "
                                                + entrenador2.getRondasGanadas()
                                                + " rondas");

                if (ganador == null) {

                        System.out.println(
                                        "La batalla termino en empate.");

                } else {

                        System.out.println(
                                        "Ganador: "
                                                        + ganador.getNombre());
                }

                scanner.close();
        }

        // Elegir Digimon

        public static Digimon elegirDigimon(
                        Scanner scanner,
                        Entrenador entrenador) {

                System.out.println(
                                "\nDigimon de "
                                                + entrenador.getNombre()
                                                + ":");

                if (entrenador.estaDisponible(1)) {

                        System.out.println(
                                        "1. "
                                                        + entrenador.getDigimon(1).getNombre()
                                                        + " - "
                                                        + entrenador.getDigimon(1).getTipo());
                }

                if (entrenador.estaDisponible(2)) {

                        System.out.println(
                                        "2. "
                                                        + entrenador.getDigimon(2).getNombre()
                                                        + " - "
                                                        + entrenador.getDigimon(2).getTipo());
                }

                if (entrenador.estaDisponible(3)) {

                        System.out.println(
                                        "3. "
                                                        + entrenador.getDigimon(3).getNombre()
                                                        + " - "
                                                        + entrenador.getDigimon(3).getTipo());
                }

                if (entrenador.estaDisponible(4)) {

                        System.out.println(
                                        "4. "
                                                        + entrenador.getDigimon(4).getNombre()
                                                        + " - "
                                                        + entrenador.getDigimon(4).getTipo());
                }

                System.out.print(
                                "Elige un Digimon: ");

                int opcion = scanner.nextInt();

                while (!entrenador.estaDisponible(opcion)) {

                        System.out.print(
                                        "No disponible. Elige otro: ");

                        opcion = scanner.nextInt();
                }

                return entrenador.seleccionarDigimon(opcion);
        }

        // Elegir accion

        public static int elegirAccion(
                        Scanner scanner,
                        Entrenador entrenador) {

                System.out.println(
                                "\n"
                                                + entrenador.getNombre()
                                                + ", que deseas hacer?");

                System.out.println("1. Atacar");
                System.out.println("2. Usar Digievolucion");

                System.out.print("Opcion: ");

                int opcion = scanner.nextInt();

                while (opcion != 1 && opcion != 2) {

                        System.out.print(
                                        "Elige solamente 1 o 2: ");

                        opcion = scanner.nextInt();
                }

                return opcion;
        }
}