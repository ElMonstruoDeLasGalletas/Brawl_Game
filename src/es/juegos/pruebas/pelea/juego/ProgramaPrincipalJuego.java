package es.juegos.pruebas.pelea.juego;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ProgramaPrincipalJuego {

    public static void main(String[] args) {

        ArrayList<String> gritos = new ArrayList<>();
        gritos.add("Preparate maldito deshecho");
        gritos.add("Pego como una ¡CHICA!");
        gritos.add("¡Para esto, perro!");
        gritos.add("AHHHHHHH!");
        gritos.add("¡Esquiva esto!");
        gritos.add("¡OOOOODIIIIIIIN!");
        gritos.add("Los Dioses me observan");
        gritos.add("Quitate del medio");
        gritos.add("Preparate maldito deshecho");

        Jugador Irokna = new Jugador("Irokna", 100, 20, 10, "Coraje", gritos);
        Enemigo Gladiador = new Enemigo("Gladiador", 100, 15, 10);
        Juego juego = new Juego(Irokna, Gladiador);

        juego.iniciarJuego();
    }
}

