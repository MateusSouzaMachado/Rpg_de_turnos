package models;

import templates.TemplatePersonagem;

public class Jogador extends TemplatePersonagem {

    public Jogador(String nome, int pontosVida, int defesa, int ataqueMaximo, int ataqueMinimo) {
        super(nome, pontosVida, defesa, ataqueMaximo, ataqueMinimo);
    }

    @Override
    public void atacar(TemplatePersonagem alvo) {
       int dano = dado.nextInt(ataqueMaximo - ataqueMinimo + 1) + ataqueMinimo;
       System.out.println(nome + " ataca " + alvo.getNome() + " causando " + dano + " de dano!");
       alvo.receberDano(dano);
    }

    @Override
    public void defender() {
        // Implementação da defesa
    }

    @Override
    public void receberDano(int dano) {
       this.pontosVida -= dano;
       if (pontosVida < 0) {
           pontosVida = 0;
           System.out.println(nome + " foi derrotado!");
           return;
       }
       System.out.println(nome + " recebeu " + dano + " de dano! Pontos de vida restantes: " + pontosVida);
    }
}
