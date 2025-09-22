package org.example;
import java.util.*;

public class JuegoService {
    private HashSet<Jugador> jugadoresConectados;
    private ArrayList<Jugador> ranking;
    private LinkedList<Jugador> salaDeEspera;

    public JuegoService() {
        jugadoresConectados = new HashSet<>();
        ranking = new ArrayList<>();
        salaDeEspera = new LinkedList<>();
    }

    public boolean conectarJugador(Jugador j) {
        if (jugadoresConectados.add(j)) {
            ranking.add(j);
            return true;
        }
        return false;
    }

    public boolean desconectarJugador(Jugador j) {
        if (jugadoresConectados.remove(j)) {
            ranking.remove(j);
            salaDeEspera.remove(j);
            return true;
        }
        return false;
    }

    public void mostrarJugadoresConectados() {
        System.out.println("\n=== Jugadores Conectados ===");
        for (Jugador j : jugadoresConectados) {
            System.out.println(j);
        }
    }

    public void actualizarRanking() {
        ranking.sort((a, b) -> Integer.compare(b.getPuntos(), a.getPuntos()));
    }

    public void mostrarRanking() {
        System.out.println("\n=== Ranking ===");
        for (int i = 0; i < ranking.size(); i++) {
            System.out.println((i + 1) + ". " + ranking.get(i));
        }
    }

    public void agregarASala(Jugador j) {
        if (jugadoresConectados.contains(j)) {
            salaDeEspera.add(j);
            System.out.println(j.getNickname() + " agregado a la sala de espera.");
        } else {
            System.out.println("El jugador debe estar conectado para entrar a la sala.");
        }
    }

    public void sacarDeSala() {
        if (!salaDeEspera.isEmpty()) {
            Jugador j = salaDeEspera.removeFirst();
            System.out.println(j.getNickname() + " ha salido de la sala (inicia partida).");
        } else {
            System.out.println("La sala está vacía.");
        }
    }

    public void mostrarSala() {
        System.out.println("\n=== Sala de Espera ===");
        for (Jugador j : salaDeEspera) {
            System.out.println(j);
        }
    }
}