package es.juegos.pruebas.pelea.juego;

import java.util.Random;
import java.util.Scanner;

class Juego {
    Jugador jugador;
    Enemigo enemigo;

    public Juego(Jugador jugador, Enemigo enemigo) {
        this.jugador = jugador;
        this.enemigo = enemigo;
    }

    public void mostrarEstado() {
        System.out.println(jugador.nombre + " - Vida: " + jugador.vida);
        System.out.println(enemigo.nombre + " - Vida: " + enemigo.vida);
    }

    public void turnoJugador() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Elige una acción:");
        System.out.println("1. Atacar");
        System.out.println("2. Defender");
        int opcion = scanner.nextInt();

        if (opcion == 1) {
            Random rand = new Random();
            String gritoAleatorio = jugador.gritos.get(rand.nextInt(jugador.gritos.size()));
            System.out.println(gritoAleatorio);  
            System.out.println("¡Atacas!");
            enemigo.recibirDanio(jugador.atacar());
        } else if (opcion == 2) {
            System.out.println("Te defiendes!");
            jugador.defensa += 5;
        }
    }

    public void turnoEnemigo() {
        Random rand = new Random();
        System.out.println("Es el turno del enemigo...");
        if (rand.nextInt(2) == 0) {
            System.out.println("El enemigo ataca!");
            jugador.recibirDanio(enemigo.atacar());
        } else {
            System.out.println("El enemigo se defiende!");
            enemigo.defensa += 5;  // Aumento temporal de defensa
        }
    }

    public void iniciarJuego() {
        while (jugador.estaVivo() && enemigo.estaVivo()) {
            mostrarEstado();
            turnoJugador();
            if (!enemigo.estaVivo()) break;
            turnoEnemigo();
        }

        if (jugador.estaVivo()) {
            System.out.println("¡Vives otro día...");
        } else {
            System.out.println("Has muerto...");
        }
    }
}
