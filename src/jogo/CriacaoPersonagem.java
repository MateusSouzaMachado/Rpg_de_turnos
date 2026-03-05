package jogo;

import models.Jogador;

public class CriacaoPersonagem {

   public static Jogador escolhendoClasse(int classe, String nome){
     switch (classe) {
            case 1:
                return new Jogador(nome, 100, 10, 20, 5); // Guerreiro
            default:
                System.out.println("Classe inválida!");
                return null;
        }
   }
}
