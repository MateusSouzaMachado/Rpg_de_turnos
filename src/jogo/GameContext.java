package jogo;

import java.util.Scanner;

import models.Jogador;

public class GameContext {

    public Scanner sc;
    public Jogador jogador;

    public GameContext(Scanner sc){
        this.sc = sc;
        this.jogador = null;
    }

}
