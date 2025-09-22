package org.example;
// Jugador.java


import java.util.Objects;

public class Jugador {
    private String nickname;
    private int nivel;
    private int puntos;

    public Jugador(String nickname, int nivel, int puntos) {
        this.nickname = nickname;
        this.nivel = nivel;
        this.puntos = puntos;
    }

    public String getNickname() {
        return nickname;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jugador jugador = (Jugador) o;
        return Objects.equals(nickname, jugador.nickname);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nickname);
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "nickname='" + nickname + '\'' +
                ", nivel=" + nivel +
                ", puntos=" + puntos +
                '}';
    }
}